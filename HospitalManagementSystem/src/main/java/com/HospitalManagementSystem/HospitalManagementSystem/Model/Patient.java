package com.HospitalManagementSystem.HospitalManagementSystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import java.time.LocalDateTime;

import lombok.Data;

@Entity
@Table(name="Patient")
@Data

public class Patient {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="pid", nullable = false, unique=true)
    private long pid;

    @Column(name="pname")
    private String pname;

    @Column(name="age")
    private Long age;

    @Column(name="gender")
    private String gender;

    @Column(name="pcontact")
    private String pcontact;

    @Column(name="email")
    private String email;

    @Column(name="admissionDate")
    private LocalDateTime admissionDate;

    @Column(name="dischargeDate")
    private LocalDateTime dischargeDate;
}
