package com.example.demo.dtos;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record LeaveRequestCreate(
        @NotNull(message = "Reason is required")
        @Size(min = 2, max = 100, message = "min is 2 chars , max is 100")
        String reason,
        @NotNull(message = "startDate is required")
        @FutureOrPresent(message = "Start Date Should be now or from the future")
        LocalDate startDate,
        @NotNull(message = "endDate is required")
        @FutureOrPresent(message = "End Date should be now or from the future")
        LocalDate endDate
) {
}
