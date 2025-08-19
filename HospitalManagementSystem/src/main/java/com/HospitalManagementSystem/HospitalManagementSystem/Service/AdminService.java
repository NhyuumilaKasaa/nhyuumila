package com.HospitalManagementSystem.HospitalManagementSystem.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Admin;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public Admin getAdminByUsername(String username) {
        return adminRepository.findByUsername(username);
    }

}
