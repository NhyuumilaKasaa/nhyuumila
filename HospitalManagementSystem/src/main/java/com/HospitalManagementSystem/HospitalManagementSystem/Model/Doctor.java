package com.HospitalManagementSystem.HospitalManagementSystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import lombok.Data;

@Entity
@Table(name="Doctor")
@Data

public class Doctor {

    @Id
    @Column(name="did", nullable = false, unique=true)
    private String did;

    @Column(name="dname")
    private String dname;

    @Column(name="department")
    private String department;

    @Column(name="dcontact")
    private String dcontact;

    @Column(name="dstatus")
    private String dstatus;

    @Column(name="availableDays")
    private String availableDays; 
}
