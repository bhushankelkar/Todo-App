package com.todoapp.todo.dto;

import com.todoapp.todo.enums.TaskPriority;
import com.todoapp.todo.enums.TaskStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class TaskRequest implements Serializable {
    @NotBlank(message = "Title cannot be blank")
    private String title;
    private String description;
    @NotNull(message = "Due date cannot be blank")
    @FutureOrPresent
    private LocalDate dueDate;
    @NotNull
    private UUID userUuid;
    @NotNull(message = "Priority is required")
    private TaskPriority priority;
    @NotNull(message = "Status is required")
    private TaskStatus status;
}
