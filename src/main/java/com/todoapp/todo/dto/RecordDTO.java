package com.todoapp.todo.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RecordDTO {
    private String id;
    private String name;
    private LocalDateTime timestamp;
}
