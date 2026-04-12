package me.mason.jelloapi.service;

import me.mason.jelloapi.dto.user.TokenResponse;
import me.mason.jelloapi.dto.user.UserResponse;
import me.mason.jelloapi.exception.BadRequestException;
import me.mason.jelloapi.exception.InvalidTokenException;
import me.mason.jelloapi.mapping.UserMapper;
import me.mason.jelloapi.model.AppUser;
import me.mason.jelloapi.model.RefreshToken;
import me.mason.jelloapi.repository.AppUserRepository;
import me.mason.jelloapi.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final AppUserRepository userRepository;
    private final long refreshTokenExpirationMs;
    private final JWTService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;
    private final TokenBlacklistService tokenBlacklistService;
    private final CurrentUserService userService;
    private final UserMapper mapper;

    public AuthService(
            PasswordEncoder passwordEncoder,
            AppUserRepository userRepository,
            JWTService jwtService,
            RefreshTokenRepository refreshTokenRepository,
            @Value("${security.jwt.refresh-token-expiration-ms}") long refreshTokenExpirationMs,
            TokenBlacklistService tokenBlacklistService,
            CurrentUserService userService,
            UserMapper mapper
    ) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.refreshTokenExpirationMs = refreshTokenExpirationMs;
        this.jwtService = jwtService;
        this.refreshTokenRepository = refreshTokenRepository;
        this.tokenBlacklistService = tokenBlacklistService;
        this.userService = userService;
        this.mapper = mapper;

    }

    public UserResponse register(String username, String password) {
        final String trimmedUsername = username.trim();

        if (trimmedUsername.isEmpty()) throw new IllegalArgumentException("Username cannot be blank");

        if (userRepository.existsByUsername(trimmedUsername))
            throw new IllegalArgumentException("Username already exists");

        final AppUser user = new AppUser(
                trimmedUsername,
                passwordEncoder.encode(password),
                "USER"
        );

        final AppUser savedUser = userRepository.save(user);

        return mapper.toResponse(savedUser);
    }

    public UserResponse getCurrentUser(String username) {
        final AppUser user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("User not found"));

        return new UserResponse(user.getId(), user.getUsername(), user.getRole());
    }

    public TokenResponse login(String username, String password) {
        final AppUser user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("Invalid credentials"));

        if (!passwordEncoder.matches(password, user.getPassword()))
            throw new BadRequestException("Invalid credentials");

        final String token = jwtService.generateToken(user.getUsername());
        final String refreshTokenValue = UUID.randomUUID().toString();
        final RefreshToken refreshToken = new RefreshToken(
                refreshTokenValue,
                Instant.now().plusMillis(refreshTokenExpirationMs),
                user
        );
        refreshTokenRepository.save(refreshToken);
        return new TokenResponse(token, refreshTokenValue, "Bearer", jwtService.getExpirationTime());
    }

    public TokenResponse refreshToken(String refreshTokenValue) {
        System.out.println("TOKEN RECEIVED: " + refreshTokenValue);
        final RefreshToken storedToken = refreshTokenRepository.findByToken(refreshTokenValue)
                .orElseThrow(() -> new InvalidTokenException("Invalid refresh token"));

        if (storedToken.isRevoked() || storedToken.isExpired())
            throw new InvalidTokenException("Refresh token expired");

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
        final String newAccessToken = jwtService.generateToken(user.getUsername());
        return new TokenResponse(newAccessToken, newRefreshTokenValue, "Bearer", jwtService.getExpirationTime());
    }

    public void logout(String accessToken, String refreshTokenValue) {
        if (accessToken != null && jwtService.isValid(accessToken)) {
            final String tokenId = jwtService.getTokenId(accessToken);
            final Instant expiresAt = jwtService.getExpirationDate(accessToken).toInstant();
            tokenBlacklistService.blacklist(tokenId, expiresAt);
        }

        refreshTokenRepository.findByToken(refreshTokenValue).ifPresent(token -> {
            token.setRevoked(true);
            refreshTokenRepository.save(token);
        });
    }

    public UserResponse getCurrentUser() {
        final AppUser user = userService.getCurrentUser();
        return mapper.toResponse(user);
    }
}
