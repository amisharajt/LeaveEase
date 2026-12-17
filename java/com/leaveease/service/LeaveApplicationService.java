package com.leaveease.service;

import java.util.List;
import java.util.Optional;

import com.leaveease.entity.Employee;
import com.leaveease.entity.LeaveApplication;

public interface LeaveApplicationService {
	public LeaveApplication applyForLeave(LeaveApplication leaveApplication, Employee employee);

	public List<LeaveApplication> getAllApplications();

	public List<LeaveApplication> getMyApplications(Long empId);

	public Optional<LeaveApplication> getApplicationById(Long leaveId);

	public LeaveApplication approveLeave(Long leaveId, String adminRemark);

	public LeaveApplication rejectLeave(Long leaveId, String adminRemark);
}
