package com.HospitalManagementSystem.HospitalManagementSystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToOne;

import lombok.Data;

@Entity
@Table(name="MedicalRecord")
@Data

public class MedicalRecord {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="mid", nullable = false, unique=true)
    private Long mid;

    @OneToOne
    @JoinColumn(name="pid", referencedColumnName = "pid")
    private Patient pid;

    @ManyToOne
    @JoinColumn(name="did", referencedColumnName="did")
    private Doctor did;

    @Column(name="diagnosis")
    private String diagnosis;

    @Column(name="prescription")
    private String prescription;

    @Column(name="testDone")
    private String testDone;

}
