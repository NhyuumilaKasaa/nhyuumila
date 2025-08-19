package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Appointment;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.AppointmentRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Doctor;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.DoctorRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Service.AppointmentService;

@RestController
public class AppointmentController {
    
    @Autowired
    private AppointmentRepository appointmentRepository;

   @Autowired
   private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/appointment")
    public String appointment(
        @RequestParam String pname,
        @RequestParam String did,
        @RequestParam LocalDateTime appointmentDate,
        @RequestParam LocalTime appointmentTime,
        @RequestParam String appStatus
    ){

        Patient patient = patientRepository.findByPname(pname);

        Doctor doctor = doctorRepository.findByDid(did);

        Appointment appoint = new Appointment();

        appoint.setPid(patient);
        appoint.setPname(pname);
        appoint.setDid(doctor);
        appoint.setAppointmentDate(appointmentDate);
        appoint.setAppointmentTime(appointmentTime);
        appoint.setAppStatus(appStatus);

    appointmentRepository.save(appoint);

    return "appointment";
    }


    // Get appointment details by patient name.

    @GetMapping("/appointment/{pname}")
    public ResponseEntity<List<Appointment>> getAppointmentByPname(@PathVariable String pname) {

        List<Appointment> appointments = appointmentService.getAppointmentByPname(pname);
        return ResponseEntity.ok(appointments);
    }

    // Delete appointment by appointment ID.

    @DeleteMapping("/appointment/{apid}")
    public ResponseEntity<String> deleteAppointmentByApid(@PathVariable Long apid){
        appointmentService.deleteAppointmentByApid(apid);
        return ResponseEntity.ok("Appointment with ID " + apid + " deleted successfully.");
    }


    // Update appointment.

    @PatchMapping("/appointment")
    public ResponseEntity<Appointment> createAppointment(
        @RequestParam String pname,
        @RequestParam String did,
        @RequestParam LocalDateTime appointmentDate,
        @RequestParam LocalTime appointmentTime,
        @RequestParam String appStatus
    ){
        Appointment appointment=appointmentService.createAppointment(pname, did, appointmentDate, appointmentTime, appStatus);
        return ResponseEntity.ok(appointment);
    }

}
