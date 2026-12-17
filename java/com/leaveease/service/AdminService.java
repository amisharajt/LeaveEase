package com.leaveease.service;

import java.util.Optional;

import com.leaveease.entity.Admin;

public interface AdminService {

	Admin login(String username, String password);
	public Optional<Admin> getAdminByUsername(String username);
	 

}
