package me.mason.jelloapi.service;

import me.mason.jelloapi.exception.BadRequestException;
import me.mason.jelloapi.model.AppUser;
import me.mason.jelloapi.repository.AppUserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserDetailsService implements UserDetailsService {

    private final AppUserRepository repository;

    public AppUserDetailsService(AppUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        final AppUser user = repository.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("User not found with username: " + username));

        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole())))
                .build();
    }

    public AppUser findByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("User not found with username: " + username));
    }
}
