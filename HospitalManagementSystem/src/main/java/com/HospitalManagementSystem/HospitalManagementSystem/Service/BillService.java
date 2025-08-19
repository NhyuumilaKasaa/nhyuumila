package com.HospitalManagementSystem.HospitalManagementSystem.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Bill;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.BillRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientRepository;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private PatientRepository patientRepository;

    // Find bill by patient ID.

    public List<Bill> getBillByPid(Long pid){

        Patient patient = patientRepository.findByPid(pid);
        return billRepository.findByPid(patient);
    }

}
