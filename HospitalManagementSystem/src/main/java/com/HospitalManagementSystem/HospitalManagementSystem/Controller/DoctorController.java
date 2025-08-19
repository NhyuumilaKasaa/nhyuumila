package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Doctor;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.DoctorRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.DoctorService;

@RestController
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DoctorService doctorService;

    @PostMapping("/doctorsave")
    public String Doctor(
        @RequestParam String dname,
        @RequestParam String department,
        @RequestParam String dcontact,
        @RequestParam String dstatus,
        @RequestParam String availableDays
    ){
        // Add new doctor ID.

        String savedDoctorId=doctorService.createDoctor(department);

        Doctor doctor = new Doctor();
        
        doctor.setDid(savedDoctorId);
        doctor.setDname(dname);
        doctor.setDepartment(department);
        doctor.setDcontact(dcontact);
        doctor.setDstatus(dstatus);
        doctor.setAvailableDays(availableDays);

        doctorRepository.save(doctor);

    return "doctor";
    }

    // Get doctor by ID.

    @GetMapping("/doctor/{did}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable String did)
    {
        Doctor doctor = doctorService.getDoctorById(did);
        return ResponseEntity.ok(doctor);
    }

}
