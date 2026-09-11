package com.example.demo.services;

import com.example.demo.abstracts.EmployeeService;
import com.example.demo.dtos.EmployeeCreate;
import com.example.demo.dtos.EmployeeUpdate;
import com.example.demo.models.Department;
import com.example.demo.models.Employee;
import com.example.demo.repos.DepartmentRepo;
import com.example.demo.repos.EmployeeRepo;
import com.example.demo.shared.CustomResponseException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private DepartmentRepo departmentRepo;
    @Autowired
    private EmailService emailService;

    @Override
    @PreAuthorize("hasRole('ADMIN') OR @securityUtils.isOwner(#employeeId)")
    public Employee findOne(UUID employeeId) {
        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Employee with id " + employeeId + " Not Found"
                ));
        return employee;
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepo.findAll();
    }

    @Transactional
    @Override
    public Employee createOne(EmployeeCreate employeeCreate) {
        Employee employee = new Employee();
        employee.setFirstName(employeeCreate.firstName());
        employee.setLastName(employeeCreate.lastName());
        employee.setEmail(employeeCreate.email());
        employee.setPhoneNumber(employeeCreate.phoneNumber());
        employee.setHireDate(employeeCreate.hireDate());
        employee.setPosition(employeeCreate.position());
        String token = generateAccountCreationToken();
        employee.setVerified(false);
        employee.setAccountCreationToken(token);
        emailService.sendAccountCreationEmail(
                employee.getEmail(),
                token
        );
        Department department = departmentRepo.findById(employeeCreate.departmentId())
                .orElseThrow(() -> {
                    throw CustomResponseException
                            .ResourceNotFound(
                                    "Department with Id " + employeeCreate.departmentId() + " Not Found"
                            );
                });
        employee.setDepartment(department);
        employeeRepo.save(employee);
        return employee;
    }

    @Override
    public void deleteOne(UUID employeeId) {
        Optional<Employee> employee = employeeRepo.findById(employeeId);
        employee.ifPresent(
                emp -> employeeRepo.deleteById(emp.getId())
        );
    }

    @Override
    @PreAuthorize("hasRole('ADMIN') OR @securityUtils.isOwner(#employeeId)")
    public Employee updateOne(UUID employeeId, EmployeeUpdate employeeUpdate) {
        Employee existingEmployee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Employee with id " + employeeId + " Not Found"
                ));
        existingEmployee.setFirstName(employeeUpdate.firstName());
        existingEmployee.setLastName(employeeUpdate.lastName());
        existingEmployee.setPhoneNumber(employeeUpdate.phoneNumber());
        existingEmployee.setPosition(employeeUpdate.position());

        employeeRepo.save(existingEmployee);
        return existingEmployee;
    }


    private String generateAccountCreationToken() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }

}
