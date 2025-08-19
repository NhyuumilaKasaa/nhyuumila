package com.HospitalManagementSystem.HospitalManagementSystem.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Appointment;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.AppointmentRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Doctor;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.DoctorRepository;


@Service
public class AppointmentService {

    @Autowired 
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    public List<Appointment> getAppointmentByPname(String pname){

        Patient patient = patientRepository.findByPname(pname);
        return appointmentRepository.findByPid(patient);
    }

    public Appointment deleteAppointmentByApid(Long apid){

        return appointmentRepository.deleteByApid(apid);
    }

    public Appointment createAppointment(String pname, String did, LocalDateTime appointmentDate, LocalTime appointmentTime, String appStatus){

        Doctor doctor=doctorRepository.findByDid(did);

        Appointment app=new Appointment();
        
        app.setDid(doctor);
        app.setAppointmentDate(appointmentDate);
        app.setAppointmentTime(appointmentTime);
        app.setAppStatus(appStatus);
        
        appointmentRepository.save(app);
        return app;
    }

}
