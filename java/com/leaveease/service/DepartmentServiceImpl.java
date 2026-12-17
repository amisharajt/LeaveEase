package com.leaveease.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.leaveease.entity.Department;
import com.leaveease.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    // Add department
    @Override
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // Get all departments
    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // Get department by ID
    @Override
    public Optional<Department> getDepartmentById(Long deptId) {
        return departmentRepository.findById(deptId);
    }

    // Update department
    @Override
    public Department updateDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // Delete department
    @Override
    public void deleteDepartment(Long deptId) {
        departmentRepository.deleteById(deptId);
    }
}
