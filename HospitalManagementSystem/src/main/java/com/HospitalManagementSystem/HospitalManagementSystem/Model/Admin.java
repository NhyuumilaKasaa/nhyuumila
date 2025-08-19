package com.HospitalManagementSystem.HospitalManagementSystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import lombok.Data;

@Entity
@Table(name="Admin")
@Data

public class Admin {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="aId", nullable = false, unique=true)
    private Long aId;

    @Column(name="username")
    private String username;

    @Column(name="password")
    private String password;

    @Column(name="role")
    private String role;

    @Column(name="department")
    private String department;

}
