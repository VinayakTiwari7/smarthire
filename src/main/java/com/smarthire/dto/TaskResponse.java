package com.smarthire.dto;

import com.smarthire.model.TaskStatus;

import java.time.LocalDate;

public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        LocalDate dueDate,
        String assignedToEmail,
        String batchName
) {}