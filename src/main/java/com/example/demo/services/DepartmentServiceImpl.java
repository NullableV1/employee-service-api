package com.example.demo.services;

import com.example.demo.abstracts.DepartmentService;
import com.example.demo.dtos.DepartmentCreate;
import com.example.demo.models.Department;
import com.example.demo.repos.DepartmentRepo;
import com.example.demo.shared.CustomResponseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepo departmentRepo;

    @Override
    public Department findOne(UUID departmentId) {
        return departmentRepo.findById(departmentId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Department with id " + departmentId + " Not Found"
                ));
    }

    @Override
    public List<Department> findAll() {
        return departmentRepo.findAll();
    }

    @Override
    public Department createOne(DepartmentCreate departmentCreate) {
        Department department = new Department();
        department.setName(departmentCreate.name());
        departmentRepo.save(department);
        return department;
    }

    @Override
    public void deleteOne(UUID departmentId) {
        Optional<Department> department
                = departmentRepo.findById(departmentId);
        department.ifPresent(
                dep -> departmentRepo.deleteById(dep.getId())
        );
    }

    @Override
    public Department updateOne(
            UUID departmentId,
            DepartmentCreate departmentCreate
    ) {
        Department existingDepartment = departmentRepo
                .findById(departmentId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Employee with id " + departmentId + " Not Found"
                ));
        existingDepartment.setName(departmentCreate.name());
        departmentRepo.save(existingDepartment);
        return existingDepartment;
    }

}
