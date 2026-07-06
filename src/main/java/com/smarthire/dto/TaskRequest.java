package com.smarthire.dto;

import com.smarthire.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record TaskRequest(
        @NotBlank String title,
        String description,
        @NotNull LocalDate dueDate,
        @NotNull Long assignedToId,
        @NotNull Long batchId
) {}