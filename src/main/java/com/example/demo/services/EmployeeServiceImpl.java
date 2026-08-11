package com.example.demo.services;

import com.example.demo.abstracts.EmployeeService;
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
    public Employee createOne(Employee emp) {
        emp.setId(UUID.randomUUID());
        emp.setDepartmentId(UUID.randomUUID());
        employees.add(emp);
        return emp;
    }

    @Override
    public void deleteOne(UUID employeeId) {
        Optional<Employee> employee = employees
                .stream().filter(emp -> emp.getId()
                        .equals(employeeId)).findFirst();
        employee.ifPresent(emp -> employees.remove(emp));
    }

    @Override
    public Employee updateOne(UUID employeeId, Employee employee) {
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
        return employee;
    }

}
