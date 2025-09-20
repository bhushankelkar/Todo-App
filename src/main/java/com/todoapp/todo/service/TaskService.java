package com.todoapp.todo.service;

import com.todoapp.todo.dto.AssignTaskRequestDTO;
import com.todoapp.todo.dto.TaskRequest;
import com.todoapp.todo.dto.TaskResponse;
import com.todoapp.todo.enums.TaskPriority;
import com.todoapp.todo.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.UUID;

public interface TaskService {
    TaskResponse createTask(TaskRequest taskRequest);
    Page<TaskResponse> getAll(Boolean completed, String title, LocalDate from, LocalDate to, TaskPriority priority, TaskStatus status, Pageable pageable);
    TaskResponse getByUuid(UUID uuid);
    TaskResponse update(TaskRequest taskRequest, UUID uuid);
    TaskResponse markAsCompleted(UUID uuid);
    TaskResponse assign(UUID taskUuid, AssignTaskRequestDTO dto);
    void delete(UUID uuid);
}
