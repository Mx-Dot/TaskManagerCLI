package me.mason.jelloapi.controller;

import jakarta.validation.Valid;
import me.mason.jelloapi.dto.user.RegistrationRequest;
import me.mason.jelloapi.dto.user.UserResponse;
import me.mason.jelloapi.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegistrationRequest request) {
        final UserResponse createdUser = authService.register(request.username(), request.password());

        return ResponseEntity.ok(createdUser);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(Authentication authentication) {
        final UserResponse currentUser = authService.getCurrentUser(authentication.getName());

        return ResponseEntity.ok(currentUser);
    }
}
