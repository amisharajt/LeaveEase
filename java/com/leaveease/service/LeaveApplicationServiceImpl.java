
package com.leaveease.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.leaveease.entity.Employee;
import com.leaveease.entity.LeaveApplication;
import com.leaveease.repository.LeaveApplicationRepository;

@Service
public class LeaveApplicationServiceImpl implements LeaveApplicationService{

    @Autowired
    private LeaveApplicationRepository leaveApplicationRepository;

    // Apply for leave
    @Override
    public LeaveApplication applyForLeave(LeaveApplication leaveApplication,
                                           Employee employee) {

        leaveApplication.setEmployee(employee);
        leaveApplication.setStatus("PENDING");
        leaveApplication.setAppliedDate(LocalDate.now());

        return leaveApplicationRepository.save(leaveApplication);
    }

    // Admin: View all leave applications
    @Override
    public List<LeaveApplication> getAllApplications() {

        return leaveApplicationRepository.findAll();
    }

    // Employee: View only their own applications
    @Override
    public List<LeaveApplication> getMyApplications(Long empId) {

        return leaveApplicationRepository.findByEmployee_EmpId(empId);
    }

    // Admin: Get one leave application
    @Override
    public Optional<LeaveApplication> getApplicationById(Long leaveId) {

        return leaveApplicationRepository.findById(leaveId);
    }

    // Admin: Approve leave
    @Override
    public LeaveApplication approveLeave(Long leaveId, String adminRemark) {
    	
        LeaveApplication leaveApplication =
                leaveApplicationRepository.findById(leaveId)
                .orElseThrow(() ->
                    new RuntimeException("Leave application not found"));
        
    	if (!leaveApplication.getStatus().equals("PENDING")) {
    	    throw new RuntimeException(
    	        "This leave application has already been processed");
    	}
    	
        leaveApplication.setStatus("APPROVED");
        leaveApplication.setAdminRemark(adminRemark);

        return leaveApplicationRepository.save(leaveApplication);
    }

    // Admin: Reject leave
    @Override
    public LeaveApplication rejectLeave(Long leaveId, String adminRemark) {

        LeaveApplication leaveApplication =
                leaveApplicationRepository.findById(leaveId)
                .orElseThrow(() ->
                    new RuntimeException("Leave application not found"));

        leaveApplication.setStatus("REJECTED");
        leaveApplication.setAdminRemark(adminRemark);

        return leaveApplicationRepository.save(leaveApplication);
    }
}
