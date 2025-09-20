package com.todoapp.todo.utility;

import com.todoapp.todo.dto.UserResponse;
import com.todoapp.todo.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public static UserResponse toDto(User user){
        return UserResponse.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .uuid(user.getUuid())
                .fullName(user.getFullName())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
