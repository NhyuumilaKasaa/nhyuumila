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

import lombok.Data;

@Entity
@Table(name="Bill")
@Data

public class Bill {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="bid", nullable = false, unique=true)
    private Long bid;

    @OneToOne
    @JoinColumn(name="pid", referencedColumnName="pid")
    private Patient pid;

    @Column(name="totalAmount")
    private Long totalAmount;

    @Column(name="paidStatus")
    private String paidStatus;

    @Column(name="paidDate")
    private LocalDateTime paidDate;
    
}
