package com.HospitalManagementSystem.HospitalManagementSystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import lombok.Data;

@Entity
@Table(name="Room")
@Data

public class Room {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="rId", nullable = false, unique=true)
    private long rId;

    @Column(name="roomNum")
    private Long roomNum;

    @Column(name="roomType")
    private String roomType;

    @Column(name="roomstatus")
    private String roomStatus;

}
