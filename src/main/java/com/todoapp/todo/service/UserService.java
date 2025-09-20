package com.todoapp.todo.service;

import com.todoapp.todo.dto.UserRequest;
import com.todoapp.todo.dto.UserResponse;

import java.util.UUID;

public interface UserService {
    UserResponse create(UserRequest userRequest);
    UserResponse getUser(UUID uuid);

    void delete(UUID uuid);
}
