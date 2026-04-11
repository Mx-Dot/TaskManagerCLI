package me.mason.jelloapi.service;

import me.mason.jelloapi.dto.user.TokenResponse;
import me.mason.jelloapi.dto.user.UserResponse;
import me.mason.jelloapi.model.AppUser;
import me.mason.jelloapi.model.RefreshToken;
import me.mason.jelloapi.repository.AppUserRepository;
import me.mason.jelloapi.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    @Autowired
    private AppUserRepository repository;
    private final long refreshTokenExpirationMs;
    @Autowired
    private JWTService jWTService;
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    public AuthService(
            PasswordEncoder passwordEncoder,
            @Value("${security.jwt.refresh-token-expiration-ms}") long refreshTokenExpirationMs
    ) {
        this.passwordEncoder = passwordEncoder;
        this.refreshTokenExpirationMs = refreshTokenExpirationMs;
    }

    public UserResponse register(String username, String password) {
        String trimmedUsername = username.trim();

        if (trimmedUsername.isEmpty()) throw new IllegalArgumentException("Username cannot be blank");

        if (repository.existsByUsername(trimmedUsername)) throw new IllegalArgumentException("Username already exists");

        final AppUser user = new AppUser(trimmedUsername, passwordEncoder.encode(password), "USER");
        final AppUser savedUser = repository.save(user);

        return new UserResponse(savedUser.getId(), savedUser.getUsername(), savedUser.getRole());
    }

    public UserResponse getCurrentUser(String username) {
        final AppUser user = repository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return new UserResponse(user.getId(), user.getUsername(), user.getRole());
    }

    public TokenResponse login(String username, String password) {
        final AppUser user = repository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!passwordEncoder.matches(password, user.getPassword()))
            throw new IllegalArgumentException("Invalid credentials");

        final String token = jWTService.generateToken(user.getUsername());
        final String refreshTokenValue = UUID.randomUUID().toString();
        final RefreshToken refreshToken = new RefreshToken(
                refreshTokenValue,
                Instant.now().plusMillis(refreshTokenExpirationMs),
                user
        );
        return new TokenResponse(token, refreshTokenValue, "Bearer", jWTService.getExpirationTime());
    }

    public TokenResponse refreshToken(String refreshTokenValue) {
        final RefreshToken storedToken = refreshTokenRepository.findByToken(refreshTokenValue)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));

        if (storedToken.isRevoked() || storedToken.isExpired())
            throw new IllegalArgumentException("Refresh token expired");

        final AppUser user = storedToken.getUser();
        storedToken.setRevoked(true);
        refreshTokenRepository.save(storedToken);

        final String newRefreshTokenValue = UUID.randomUUID().toString();
        final RefreshToken newRefreshToken = new RefreshToken(
                newRefreshTokenValue,
                Instant.now().plusMillis(refreshTokenExpirationMs),
                user
        );
        refreshTokenRepository.save(newRefreshToken);
        final String newAccessToken = jWTService.generateToken(user.getUsername());
        return new TokenResponse(newAccessToken, newRefreshTokenValue, "Bearer", jWTService.getExpirationTime());
    }

    public void logout(String refreshTokenValue) {
        final RefreshToken storedToken = refreshTokenRepository.findByToken(refreshTokenValue)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));
        storedToken.setRevoked(true);
        refreshTokenRepository.save(storedToken);
    }
}
