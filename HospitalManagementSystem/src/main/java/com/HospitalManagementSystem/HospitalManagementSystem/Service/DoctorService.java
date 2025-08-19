package com.HospitalManagementSystem.HospitalManagementSystem.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Doctor;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.DoctorRepository;

@Service
public class DoctorService {
    
    @Autowired
    private DoctorRepository doctorRepository;

    // Get doctor by ID.

    public Doctor getDoctorById(String did) {
        return doctorRepository.findByDid(did);
    }

    // Create a new doctor ID.

    public String createDoctor(String department) {

        int count=doctorRepository.countByDepartment(department);

        String prefix=department.substring(0,3).toUpperCase();
        String generatedId=prefix+(count+1);
        return (generatedId);
    }
}
