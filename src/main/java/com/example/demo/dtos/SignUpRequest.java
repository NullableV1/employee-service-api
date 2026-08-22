package com.example.demo.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record SignUpRequest(
        @NotNull(message = "username is required")
        @Size(min = 2, max = 100, message = "min is 2 chars , max is 100")
        String username,
        @NotNull(message = "password is required")
        @Size(min = 2, max = 100, message = "min is 2 chars , max is 100")
        String password,
        @NotNull(message = "employee id  is required")
        UUID employeeId
) {
}
