package com.college.smarttransport.service;

import com.college.smarttransport.entity.Admin;
import com.college.smarttransport.repository.AdminRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public Admin registerAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    public boolean loginAdmin(String username, String password) {

        Admin admin = adminRepository.findByUsername(username);

        if (admin != null && admin.getPassword().equals(password)) {
            return true;
        }

        return false;
    }
}