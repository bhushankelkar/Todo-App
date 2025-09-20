package com.todoapp.todo.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class UserResponse {
    private UUID uuid;
    private String username;
    private String email;
    private String fullName;
    private LocalDate createdAt;
}
