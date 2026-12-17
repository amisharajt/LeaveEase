
package com.leaveease.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.leaveease.entity.Admin;
import com.leaveease.entity.Employee;
import com.leaveease.entity.LeaveApplication;
import com.leaveease.service.DepartmentService;
import com.leaveease.service.EmployeeService;
import com.leaveease.service.LeaveApplicationService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private  DepartmentService departmentService;

    @Autowired
    private LeaveApplicationService leaveApplicationService;

    // Admin dashboard
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        Admin admin = (Admin) session.getAttribute("loggedInAdmin");

        if (admin == null) {
            return "redirect:/login";
        }

        List<Employee> employees = employeeService.getAllEmployees();

        List<LeaveApplication> applications =
                leaveApplicationService.getAllApplications();

        long pendingCount = applications.stream()
                .filter(a -> "PENDING".equals(a.getStatus()))
                .count();

        long approvedCount = applications.stream()
                .filter(a -> "APPROVED".equals(a.getStatus()))
                .count();

        model.addAttribute("totalEmployees", employees.size());
        model.addAttribute("totalApplications", applications.size());
        model.addAttribute("pendingCount", pendingCount);
        model.addAttribute("approvedCount", approvedCount);

        return "admin/dashboard";
    }

    // View all employees
    @GetMapping("/employees")
    public String viewEmployees(HttpSession session, Model model) {

        if (session.getAttribute("loggedInAdmin") == null) {
            return "redirect:/login";
        }

        model.addAttribute("employees", employeeService.getAllEmployees());

        return "admin/employees";
    }

    // View all leave applications
    @GetMapping("/applications")
    public String viewApplications(HttpSession session, Model model) {

        if (session.getAttribute("loggedInAdmin") == null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "applications",
                leaveApplicationService.getAllApplications()
        );

        return "admin/applications";
    }

    // Approve leave application
    @PostMapping("/approve/{leaveId}")
    public String approveLeave(
            @PathVariable Long leaveId,
            @RequestParam(required = false) String adminRemark,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (session.getAttribute("loggedInAdmin") == null) {
            return "redirect:/login";
        }

        try {
            leaveApplicationService.approveLeave(leaveId, adminRemark);

            redirectAttributes.addFlashAttribute(
                    "success", "Leave application approved successfully!");

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return "redirect:/admin/applications";
    }

    // Reject leave application
    @PostMapping("/reject/{leaveId}")
    public String rejectLeave(
            @PathVariable Long leaveId,
            @RequestParam(required = false) String adminRemark,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (session.getAttribute("loggedInAdmin") == null) {
            return "redirect:/login";
        }

        try {
            leaveApplicationService.rejectLeave(leaveId, adminRemark);

            redirectAttributes.addFlashAttribute(
                    "success", "Leave application rejected!");

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return "redirect:/admin/applications";
    }
    
    
 // Display Add Employee form
    @GetMapping("/add-employee")
    public String showAddEmployeeForm(HttpSession session, Model model) {

        if (session.getAttribute("loggedInAdmin") == null) {
            return "redirect:/login";
        }

        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.getAllDepartments());

        return "admin/addEmployee";
    }

    // Save Employee
    @PostMapping("/save-employee")
    public String saveEmployee(
            @ModelAttribute Employee employee,
            @RequestParam Long deptId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (session.getAttribute("loggedInAdmin") == null) {
            return "redirect:/login";
        }

        employee.setEmpId(null);
        employee.setStatus("ACTIVE");

        employeeService.saveEmployee(employee, deptId);

        redirectAttributes.addFlashAttribute(
                "success", "Employee added successfully!");

        return "redirect:/admin/employees";
    }
}
