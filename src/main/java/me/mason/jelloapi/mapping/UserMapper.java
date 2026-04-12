package me.mason.jelloapi.mapping;

import me.mason.jelloapi.dto.user.UserResponse;
import me.mason.jelloapi.model.AppUser;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(AppUser user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getRole()
        );
    }
}
