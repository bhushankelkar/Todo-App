package com.todoapp.todo.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class PartnerUserDTO {
    private UUID uuid;
    private String name;
    private String email;
    // Add any other fields from partner-service response
}