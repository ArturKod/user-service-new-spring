package com.example.userservicenewspring.user;

import com.example.userservicenewspring.user.dto.CreateUserRequest;
import com.example.userservicenewspring.user.dto.UpdateUserRequest;
import com.example.userservicenewspring.user.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse create(CreateUserRequest request);

    UserResponse findById(Long id);

    List<UserResponse> findAll();

    UserResponse update(Long id, UpdateUserRequest request);

    void delete(Long id);
}