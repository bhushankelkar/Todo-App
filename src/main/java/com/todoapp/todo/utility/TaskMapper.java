package com.todoapp.todo.utility;

import com.todoapp.todo.dto.TaskResponse;
import com.todoapp.todo.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public static TaskResponse toDto(Task task){
        return TaskResponse.builder()
                .uuid(task.getUuid())
                .title(task.getTitle())
                .completed(task.isCompleted())
                .dueDate(task.getDueDate())
                .description(task.getDescription())
                .userUuid(task.getUser() != null && task.getUser().getUuid() != null ? task.getUser().getUuid() : null)
                .priority(task.getPriority())
                .status(task.getStatus())
                .build();
    }
}
