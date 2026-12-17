package com.leaveease.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.leaveease.entity.Admin;
import com.leaveease.repository.AdminRepository;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    // Find admin by username
    @Override
    public Optional<Admin> getAdminByUsername(String username) {
        return adminRepository.findByUsername(username);
    }

    // Validate admin login
    @Override
    public Admin login(String username, String password) {

        Optional<Admin> optionalAdmin =
                adminRepository.findByUsername(username);

        if (optionalAdmin.isPresent()) {

            Admin admin = optionalAdmin.get();

            if (admin.getPassword().equals(password)) {
                return admin;
            }
        }

        return null;
    }
}
