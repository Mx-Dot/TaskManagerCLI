package me.mason.jelloapi.service;

import me.mason.jelloapi.dto.user.UserResponse;
import me.mason.jelloapi.model.AppUser;
import me.mason.jelloapi.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    @Autowired
    private AppUserRepository repository;

    public AuthService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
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
}
