package com.joyfe.garage.mapper;

import com.joyfe.garage.dto.UserRequest;
import com.joyfe.garage.dto.UserResponse;
import com.joyfe.garage.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(Long id, UserRequest request) {
        return new User(
            id,
            request.username(),
            request.city(),
            request.age(),
            request.level(),
            request.verified());
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(
            user.id(),
            user.username(),
            user.city(),
            user.age(),
            user.level(),
            user.verified());
    }
}
