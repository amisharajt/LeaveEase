package com.leaveease.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.leaveease.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>{

}
