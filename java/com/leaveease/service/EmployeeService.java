package com.leaveease.service;

import java.util.List;
import java.util.Optional;

import com.leaveease.entity.Employee;

public interface EmployeeService {
	
	public Employee saveEmployee(Employee employee, Long deptId);

	public List<Employee> getAllEmployees();

	public Optional<Employee> getEmployeeById(Long empId);

	public Optional<Employee> getEmployeeByEmail(String email);

	public Employee updateEmployee(Employee employee);

	public void deleteEmployee(Long empId);

	public Employee login(String username, String password);
}
