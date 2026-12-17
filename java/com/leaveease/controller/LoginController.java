
package com.leaveease.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.leaveease.entity.Admin;
import com.leaveease.entity.Employee;
import com.leaveease.service.AdminService;
import com.leaveease.service.EmployeeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private EmployeeService employeeService;

    // Display login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    // Process login
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        @RequestParam String role,
                        HttpSession session,
                        Model model) {

        // Admin login
        if (role.equals("ADMIN")) {

            Admin admin = adminService.login(username, password);

            if (admin != null) {
                session.setAttribute("loggedInAdmin", admin);
                return "redirect:/admin/dashboard";
            }
        }

        // Employee login
        else if (role.equals("EMPLOYEE")) {

            Employee employee =
                    employeeService.login(username, password);

            if (employee != null) {
                session.setAttribute("loggedInEmployee", employee);
                return "redirect:/employee/dashboard";
            }
        }

        model.addAttribute("error", "Invalid username or password");
        return "login";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
