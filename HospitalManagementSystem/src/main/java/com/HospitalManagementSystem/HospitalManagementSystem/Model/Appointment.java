package com.HospitalManagementSystem.HospitalManagementSystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToOne;

import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;

@Entity
@Table(name="Appointment")
@Data

public class Appointment {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="apid", nullable = false, unique=true)
    private Long apid;

    @OneToOne
    @JoinColumn(name="pid", referencedColumnName="pid")
    private Patient pid;

    @Column(name="pname")
    private String pname;

    @OneToOne
    @JoinColumn(name="did", referencedColumnName = "did")
    private Doctor did;

    @Column(name="appointmentDate")
    private LocalDateTime appointmentDate;

    @Column(name="appointmentTime")
    private LocalTime appointmentTime;

    @Column(name="appStatus")
    private String appStatus;

}
