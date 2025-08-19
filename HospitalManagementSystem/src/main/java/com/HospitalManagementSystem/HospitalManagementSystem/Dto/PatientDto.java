package com.HospitalManagementSystem.HospitalManagementSystem.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class PatientDto {
    private Long pid;
    private String pname;
    private Long age;
    private String gender;
    private String pcontact;
    private String email;  
    private LocalDateTime admissionDate;
    private LocalDateTime dischargeDate;
}
