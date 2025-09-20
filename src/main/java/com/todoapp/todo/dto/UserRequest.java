package com.todoapp.todo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequest {
    @NotBlank
    private String username;
    @Email
    private String email;
    @NotBlank
    private String fullName;
    @Size(min = 6,message = "Password must be atleast 6 characters")
    private String password;
}
