package com.todoapp.todo.exception;

import com.todoapp.todo.entity.Task;

import java.util.UUID;

public class TaskNotFoundException extends RuntimeException{
    public TaskNotFoundException(Long id){
        super("Task with id " + id + " not found");
    }

    public TaskNotFoundException(UUID uuid){
        super("Task with UUID " + uuid + " not found");
    }
}
