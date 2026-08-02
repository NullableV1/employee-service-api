package com.example.demo.controllers;

import com.example.demo.models.Employee;
import com.example.demo.shared.CustomResponseException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    ArrayList<Employee> employees = new ArrayList<>();

    @GetMapping
    public ResponseEntity<ArrayList<Employee>> findAll() {
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<Employee> findOne(@PathVariable UUID employeeId) {
        Employee employee = employees
                .stream().filter(emp -> emp.getId().equals(employeeId))
                .findFirst()
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Employee with id " + employeeId + " Not Found"
                ));

        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Employee> createOne(
            @RequestBody @Valid Employee emp) {
        emp.setId(UUID.randomUUID());
        emp.setDepartmentId(UUID.randomUUID());
        employees.add(emp);
        return new ResponseEntity<>(emp, HttpStatus.CREATED);
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Void> deleteOne(@PathVariable UUID employeeId) {
        Optional<Employee> employee = employees
                .stream().filter(emp -> emp.getId()
                        .equals(employeeId)).findFirst();
        employee.ifPresent(emp -> employees.remove(emp));
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("{employeeId}")
    public ResponseEntity<Employee> updateOne(
            @PathVariable UUID employeeId,
            @RequestBody @Valid Employee employee
    ) {
        Employee existingEmployee = employees
                .stream().filter(emp -> emp.getId().equals(employeeId))
                .findFirst()
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Employee with id " + employeeId + " Not Found"
                ));

        int index = employees.indexOf(existingEmployee);
        employee.setId(existingEmployee.getId());
        employee.setDepartmentId(existingEmployee.getDepartmentId());
        employees.set(index, employee);
        return new ResponseEntity<>(existingEmployee, HttpStatus.OK);
    }
}
