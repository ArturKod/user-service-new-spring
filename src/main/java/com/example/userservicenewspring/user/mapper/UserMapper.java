package com.example.userservicenewspring.user.mapper;

import com.example.userservicenewspring.user.User;
import com.example.userservicenewspring.user.dto.CreateUserRequest;
import com.example.userservicenewspring.user.dto.UpdateUserRequest;
import com.example.userservicenewspring.user.dto.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(CreateUserRequest request) {
        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        return user;
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }

    public void updateEntity(UpdateUserRequest request, User user) {
        user.setName(request.name());
        user.setEmail(request.email());
    }
}