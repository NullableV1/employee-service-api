package com.example.demo.dtos;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.UUID;

public record EmployeeCreate(
        @NotNull(message = "firstname is required")
        @Size(min = 2, max = 50, message = "min is 2 chars , max is 50")
        String firstName,
        @NotNull(message = "lastname is required")
        @Size(min = 2, max = 50, message = "min is 2 chars , max is 50")
        String lastName,
        @NotNull(message = "email is required")
        @Email(message = "Invalid Email")
        String email,
        @NotNull(message = "phoneNumber is required")
        @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid Phone Number Format")
        String phoneNumber,
        @NotNull(message = "hireDate is required")
        @PastOrPresent(message = "hire date cannot be from the future")
        LocalDate hireDate,
        @NotNull(message = "position is required")
        @Size(min = 2, max = 50, message = "min is 2 chars , max is 50")
        String position,
        @NotNull(message = "departmentId is required")
        UUID departmentId
) {
}
