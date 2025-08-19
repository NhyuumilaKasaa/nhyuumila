package com.HospitalManagementSystem.HospitalManagementSystem.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Appointment;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.Doctor;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPid(Patient pid);
    List<Appointment> findByDid(Doctor did);
    Appointment deleteByApid(Long apid);
}

// list is made because one patient can have many appointments.
// list is made because one doctor can have many appointments as well.
