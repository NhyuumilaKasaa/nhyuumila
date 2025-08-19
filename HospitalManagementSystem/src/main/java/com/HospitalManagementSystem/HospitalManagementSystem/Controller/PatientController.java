package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.PatientService;

@RestController
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @PostMapping("/patient")
    public String patient(
        @RequestParam String pname,
        @RequestParam Long age,
        @RequestParam String gender,
        @RequestParam String pcontact,
        @RequestParam String email,
        @RequestParam LocalDateTime admissionDate,
        @RequestParam LocalDateTime dischargeDate
    ){
        Patient patient=new Patient();

        patient.setPname(pname);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setPcontact(pcontact);
        patient.setEmail(email);
        patient.setAdmissionDate(admissionDate);
        patient.setDischargeDate(dischargeDate);

    patientRepository.save(patient);

    return "patient";
    }

    // Find patients by their pateint ID.

    @GetMapping("/patient/{pid}")
    public ResponseEntity<Patient> getPatientByPid(@PathVariable Long pid)
    {
        Patient patient=patientService.getPatientByPid(pid);
        return ResponseEntity.ok(patient);
    }

}
