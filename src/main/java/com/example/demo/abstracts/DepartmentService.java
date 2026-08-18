package com.example.demo.abstracts;

import com.example.demo.dtos.DepartmentCreate;
import com.example.demo.models.Department;

import java.util.List;
import java.util.UUID;

public interface DepartmentService {
    Department findOne(UUID departmentId);

    List<Department> findAll();

    Department createOne(DepartmentCreate departmentCreate);

    void deleteOne(UUID departmentId);

    Department updateOne(UUID departmentId, DepartmentCreate departmentCreate);
}
