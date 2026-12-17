
package com.leaveease.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.leaveease.entity.Employee;
import com.leaveease.entity.LeaveApplication;
import com.leaveease.service.LeaveApplicationService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private LeaveApplicationService leaveApplicationService;

    // Employee dashboard
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        Employee employee = (Employee) session.getAttribute("loggedInEmployee");

        if (employee == null) {
            return "redirect:/login";
        }

        model.addAttribute("employee", employee);

        return "employee/dashboard";
    }

    // Display leave application form
    @GetMapping("/apply-leave")
    public String showApplyLeaveForm(HttpSession session, Model model) {

        Employee employee = (Employee) session.getAttribute("loggedInEmployee");

        if (employee == null) {
            return "redirect:/login";
        }

        model.addAttribute("leaveApplication", new LeaveApplication());

        return "employee/apply-leave";
    }

    // Submit leave application
    @PostMapping("/apply-leave")
    public String applyForLeave(
            @ModelAttribute LeaveApplication leaveApplication,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes) {

        Employee employee = (Employee) session.getAttribute("loggedInEmployee");

        if (employee == null) {
            return "redirect:/login";
        }

        // Validate leave dates
        if (leaveApplication.getStartDate() == null ||
            leaveApplication.getEndDate() == null) {

            model.addAttribute("error", "Please select both leave dates.");
            return "employee/apply-leave";
        }

        if (leaveApplication.getStartDate().isBefore(LocalDate.now())) {

            model.addAttribute("error", "Leave start date cannot be in the past.");
            return "employee/apply-leave";
        }

        if (leaveApplication.getEndDate().isBefore(leaveApplication.getStartDate())) {

            model.addAttribute("error", "End date cannot be before start date.");
            return "employee/apply-leave";
        }

        // Prevent form data from setting protected fields
        leaveApplication.setLeaveId(null);
        leaveApplication.setAdminRemark(null);

        // Employee is obtained from session
        leaveApplicationService.applyForLeave(leaveApplication, employee);

        redirectAttributes.addFlashAttribute(
                "success", "Leave application submitted successfully!");

        return "redirect:/employee/my-leaves";
    }

    // View logged-in employee's leave applications
    @GetMapping("/my-leaves")
    public String myLeaves(HttpSession session, Model model) {

        Employee employee = (Employee) session.getAttribute("loggedInEmployee");

        if (employee == null) {
            return "redirect:/login";
        }

        List<LeaveApplication> applications =
                leaveApplicationService.getMyApplications(employee.getEmpId());

        model.addAttribute("applications", applications);
        model.addAttribute("employee", employee);

        return "employee/my-leaves";
    }
}
