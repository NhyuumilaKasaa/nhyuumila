package com.HospitalManagementSystem.HospitalManagementSystem.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.MedicalRecord;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.MedicalRecordRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientRepository;

@Service
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private PatientRepository patientRepository;

    public List<MedicalRecord> getMedicalRecordsByPatientId(Long pid) {
        Patient patient = patientRepository.findByPid(pid);
        return medicalRecordRepository.findByPid(patient);
    }

    public MedicalRecord updateRecord(Long pid, String diagnosis, String prescription, String testDone){

        Patient patient = patientRepository.findByPid(pid);

        List<MedicalRecord> records=medicalRecordRepository.findByPid(patient);

        // Updating the most recent record.
        MedicalRecord medrec = records.get(records.size() - 1);

        medrec.setDiagnosis(diagnosis);
        medrec.setPrescription(prescription);
        medrec.setTestDone(testDone);
        
        return medicalRecordRepository.save(medrec);

    }

}
