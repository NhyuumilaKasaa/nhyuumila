package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Admin;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.AdminRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.AdminService;

@RestController
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @PostMapping("/admin")
    public String admin(
        @RequestParam String username,
        @RequestParam String password,
        @RequestParam String role,
        @RequestParam String department
    ){
        Admin ad=new Admin();
        ad.setUsername(username);
        ad.setPassword(password);
        ad.setRole(role);
        ad.setDepartment(department);

    adminRepository.save(ad);

    return "admin";
    }

    @Autowired
    private AdminService adminService;

    @GetMapping("/admin/{username}")
    public ResponseEntity<Admin> getAdminByUsername(@PathVariable String username) {
        Admin admin = adminService.getAdminByUsername(username);
        return ResponseEntity.ok(admin);
    }
}
