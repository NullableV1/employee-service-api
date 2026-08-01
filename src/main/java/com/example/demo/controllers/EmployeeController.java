package com.example.demo.controllers;

import com.example.demo.models.Employee;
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
        Optional<Employee> employee = employees
                .stream().filter(emp -> emp.getId()
                        .equals(employeeId)).findFirst();
        if (employee.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(employee.get(), HttpStatus.OK);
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
        Optional<Employee> employeeOptional = employees
                .stream().filter(emp -> emp.getId()
                        .equals(employeeId)).findFirst();
        if (employeeOptional.isPresent()) {
            int index = employees.indexOf(employeeOptional.get());
            employee.setId(employeeOptional.get().getId());
            employee.setDepartmentId(employeeOptional.get().getDepartmentId());
            employees.set(index, employee);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(employeeOptional.get(), HttpStatus.OK);
    }
}
