package com.example.demo.services;

import com.example.demo.abstracts.EmployeeService;
import com.example.demo.dtos.EmployeeCreate;
import com.example.demo.dtos.EmployeeUpdate;
import com.example.demo.models.Employee;
import com.example.demo.shared.CustomResponseException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    ArrayList<Employee> employees = new ArrayList<>();

    @Override
    public Employee findOne(UUID employeeId) {
        Employee employee = employees
                .stream().filter(emp -> emp.getId().equals(employeeId))
                .findFirst()
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Employee with id " + employeeId + " Not Found"
                ));
        return employee;
    }

    @Override
    public ArrayList<Employee> findAll() {
        return employees;
    }

    @Override
    public Employee createOne(EmployeeCreate employeeCreate) {
        Employee employee = new Employee(
                UUID.randomUUID(),
                employeeCreate.firstName(),
                employeeCreate.lastName(),
                employeeCreate.email(),
                employeeCreate.phoneNumber(),
                employeeCreate.hireDate(),
                employeeCreate.position(),
                UUID.randomUUID()
        );
        employees.add(employee);
        return employee;
    }

    @Override
    public void deleteOne(UUID employeeId) {
        Optional<Employee> employee = employees
                .stream().filter(emp -> emp.getId()
                        .equals(employeeId)).findFirst();
        employee.ifPresent(emp -> employees.remove(emp));
    }

    @Override
    public Employee updateOne(UUID employeeId, EmployeeUpdate employeeUpdate) {
        Employee existingEmployee = employees
                .stream().filter(emp -> emp.getId().equals(employeeId))
                .findFirst()
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Employee with id " + employeeId + " Not Found"
                ));
        existingEmployee.setFirstName(employeeUpdate.firstName());
        existingEmployee.setLastName(employeeUpdate.lastName());
        existingEmployee.setPhoneNumber(employeeUpdate.phoneNumber());
        existingEmployee.setPosition(employeeUpdate.position());
        return existingEmployee;
    }

}
