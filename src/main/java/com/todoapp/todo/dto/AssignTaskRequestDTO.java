package com.todoapp.todo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class AssignTaskRequestDTO {
    @NotNull(message = "User uuid is mandatory")
    private UUID userUuid;
}
