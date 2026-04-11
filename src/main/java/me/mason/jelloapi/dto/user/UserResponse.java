package me.mason.jelloapi.dto.user;

public record UserResponse(
        Long id,
        String username,
        String role
) {
}
