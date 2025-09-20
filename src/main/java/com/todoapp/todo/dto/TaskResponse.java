package com.todoapp.todo.dto;

import com.todoapp.todo.enums.TaskPriority;
import com.todoapp.todo.enums.TaskStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class TaskResponse {
    private UUID uuid;
    private String title;
    private String description;
    private LocalDate dueDate;
    private Boolean completed;
    private UUID userUuid;
    private TaskPriority priority;
    private TaskStatus status;
}
