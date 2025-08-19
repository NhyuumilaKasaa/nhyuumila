package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.MedicalRecord;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.MedicalRecordRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.MedicalRecordService;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Doctor;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.DoctorRepository;

@RestController
public class MedicalRecordController {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private MedicalRecordService medicalRecordService;

    @PostMapping("/medical-record")
    public String medicalRecord(
        @RequestParam Long pid,
        @RequestParam String did,
        @RequestParam String diagnosis,
        @RequestParam String prescription,
        @RequestParam String testDone
    ){
        Patient patient = patientRepository.findByPid(pid);

        Doctor doctor = doctorRepository.findByDid(did);

        MedicalRecord medrec=new MedicalRecord();

        medrec.setPid(patient);
        medrec.setDid(doctor);
        medrec.setDiagnosis(diagnosis);
        medrec.setPrescription(prescription);
        medrec.setTestDone(testDone);

    medicalRecordRepository.save(medrec);

    return "medical_record";
    }

    // Find medical records by patient ID.

    @GetMapping("/medicalRecord/{pid}")
    public ResponseEntity<List<MedicalRecord>> getMedicalRecordByPid(@PathVariable Long pid) {

        List<MedicalRecord> medicalRecords = medicalRecordService.getMedicalRecordsByPatientId(pid);
        return ResponseEntity.ok(medicalRecords);
    }

    // Update medical record by patient ID.
    
    @PatchMapping("/medicalRecord/{pid}")
    public ResponseEntity<MedicalRecord> updateRecord(
        @PathVariable Long pid,
        @RequestParam(required = false) String diagnosis,
        @RequestParam(required = false) String prescription,
        @RequestParam(required = false) String testDone
    ){
        MedicalRecord updateRec=medicalRecordService.updateRecord(pid, diagnosis, prescription, testDone);
        return ResponseEntity.ok(updateRec);
    }

}
