package com.leaveease.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.leaveease.entity.LeaveApplication;

public interface LeaveApplicationRepository extends JpaRepository<LeaveApplication, Long>{
	List<LeaveApplication> findByEmployee_EmpId(Long empId);
}
