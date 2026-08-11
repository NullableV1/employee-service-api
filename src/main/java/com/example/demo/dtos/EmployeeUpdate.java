package com.example.demo.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record EmployeeUpdate(
        @NotNull(message = "firstname is required")
        @Size(min = 2, max = 50, message = "min is 2 chars , max is 50")
        String firstName,
        @NotNull(message = "lastname is required")
        @Size(min = 2, max = 50, message = "min is 2 chars , max is 50")
        String lastName,
        @NotNull(message = "phoneNumber is required")
        @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid Phone Number Format")
        String phoneNumber,
        @NotNull(message = "position is required")
        @Size(min = 2, max = 50, message = "min is 2 chars , max is 50")
        String position
) {
}
