package com.college.smarttransport.controller;

import com.college.smarttransport.entity.Admin;
import com.college.smarttransport.service.AdminService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/register")
    public Admin registerAdmin(@RequestBody Admin admin) {
        return adminService.registerAdmin(admin);
    }

    @PostMapping("/login")
    public String loginAdmin(@RequestBody Admin admin) {

        boolean success = adminService.loginAdmin(
                admin.getUsername(),
                admin.getPassword()
        );

        if (success) {
            return "Admin login successful! Welcome "
                    + admin.getName();
        }

        return "Invalid Admin Username or Password";
    }
}