package com.smarthire.dto;

import java.time.LocalDate;

public record BatchResponse(
        Long id,
        String batchName,
        LocalDate startDate,
        String managerName
) {}