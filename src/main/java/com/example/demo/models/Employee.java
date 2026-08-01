package com.example.demo.models;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class Employee {
    private UUID id;
    @NotNull(message = "firstname is required")
    @Size(min = 2, max = 50, message = "min is 2 chars , max is 50")
    private String firstName;
    @NotNull(message = "lastname is required")
    @Size(min = 2, max = 50, message = "min is 2 chars , max is 50")
    private String lastName;
    @NotNull(message = "email is required")
    @Email(message = "Invalid Email")
    private String email;
    @NotNull(message = "phoneNumber is required")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid Phone Number Format")
    private String phoneNumber;
    @NotNull(message = "hireDate is required")
    @PastOrPresent(message = "hire date cannot be from the future")
    private LocalDate hireDate;
    @NotNull(message = "position is required")
    @Size(min = 2, max = 50, message = "min is 2 chars , max is 50")
    private String position;
    private UUID departmentId;

}
