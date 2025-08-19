package com.HospitalManagementSystem.HospitalManagementSystem.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Bill;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {
    List<Bill> findByPid(Patient pid);
}
