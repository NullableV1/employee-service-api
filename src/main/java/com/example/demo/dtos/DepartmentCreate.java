package com.example.demo.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DepartmentCreate(
        @NotNull(message = "department name  is required")
        @Size(min = 2, max = 50, message = "min is 2 chars , max is 50")
        String name
) {
}
