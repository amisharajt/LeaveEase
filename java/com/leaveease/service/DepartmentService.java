package com.leaveease.service;

import java.util.List;
import java.util.Optional;

import com.leaveease.entity.Department;

public interface DepartmentService {
	public Department saveDepartment(Department department);

	public List<Department> getAllDepartments();

	public Optional<Department> getDepartmentById(Long deptId);

	public Department updateDepartment(Department department);

	public void deleteDepartment(Long deptId);
}
