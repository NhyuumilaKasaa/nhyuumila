package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Bill;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.BillRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Service.BillService;

@RestController
public class BillController {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private BillService billService;

    @PostMapping("/bill")
    public String bill(
        @RequestParam Long pid,
        @RequestParam Long totalAmount,
        @RequestParam String paidStatus,
        @RequestParam LocalDateTime paidDate
    ){
        Patient patient = patientRepository.findByPid(pid);
        Bill bill=new Bill();

        bill.setPid(patient);
        bill.setTotalAmount(totalAmount);
        bill.setPaidStatus(paidStatus);
        bill.setPaidDate(paidDate);

        billRepository.save(bill);

        return "bill";

     }

    // Find bill by patient ID.
    @GetMapping("/bill/{pid}")
    public ResponseEntity<List<Bill>> getBillByPid(@PathVariable Long pid)
    {
        List<Bill> bills = billService.getBillByPid(pid);
        return ResponseEntity.ok(bills);
    }
}
