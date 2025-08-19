package com.HospitalManagementSystem.HospitalManagementSystem.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.MedicalRecord;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.Doctor;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
    List<MedicalRecord> findByPid(Patient pid);
    MedicalRecord findByDid(Doctor did);
}
