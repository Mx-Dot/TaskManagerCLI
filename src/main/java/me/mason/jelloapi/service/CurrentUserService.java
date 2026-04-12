package me.mason.jelloapi.service;

import me.mason.jelloapi.exception.ResourceNotFoundException;
import me.mason.jelloapi.model.AppUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {

    private final AppUserDetailsService userService;

    public CurrentUserService(AppUserDetailsService userService) {
        this.userService = userService;
    }

    public AppUser getCurrentUser() {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getName() == null)
            throw new ResourceNotFoundException("User not authenticated");

        return userService.findByUsername(authentication.getName());
    }
}
