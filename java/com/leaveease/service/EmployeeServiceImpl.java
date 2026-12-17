
package com.leaveease.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.leaveease.entity.Department;
import com.leaveease.entity.Employee;
import com.leaveease.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private DepartmentService departmentService;

	// Add employee
	@Override
	public Employee saveEmployee(Employee employee, Long deptId) {

	    Department department = departmentService.getDepartmentById(deptId)
	            .orElseThrow(() -> new RuntimeException("Department not found"));

	    employee.setDepartment(department);

	    return employeeRepository.save(employee);
	}

	// Get all employees
	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	// Get employee by ID
	@Override
	public Optional<Employee> getEmployeeById(Long empId) {
		return employeeRepository.findById(empId);
	}

	// Find employee by email
	@Override
	public Optional<Employee> getEmployeeByEmail(String email) {
		return employeeRepository.findByEmail(email);
	}

	// Update employee
	@Override
	public Employee updateEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	// Delete employee
	@Override
	public void deleteEmployee(Long empId) {
		employeeRepository.deleteById(empId);
	}

	//employee login
	@Override
	public Employee login(String email, String password) {

		Optional<Employee> optionalEmployee = employeeRepository.findByEmail(email);

		if (optionalEmployee.isPresent()) {

			Employee employee = optionalEmployee.get();

			if (employee.getPassword().equals(password)) {
				return employee;
			}
		}

		return null;
	}

}
