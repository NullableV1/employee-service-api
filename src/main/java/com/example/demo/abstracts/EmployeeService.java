package com.example.demo.abstracts;

import com.example.demo.dtos.EmployeeCreate;
import com.example.demo.dtos.EmployeeUpdate;
import com.example.demo.models.Employee;

import java.util.ArrayList;
import java.util.UUID;

public interface EmployeeService {
    Employee findOne(UUID employeeId);

    ArrayList<Employee> findAll();

    Employee createOne(EmployeeCreate employeeCreate);

    void deleteOne(UUID employeeId);

    Employee updateOne(UUID employeeId, EmployeeUpdate employee);
}
