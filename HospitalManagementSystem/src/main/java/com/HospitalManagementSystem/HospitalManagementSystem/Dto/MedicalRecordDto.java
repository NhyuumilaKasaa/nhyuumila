package com.HospitalManagementSystem.HospitalManagementSystem.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class MedicalRecordDto {
    private Long mid;
    private Long pid; 
    private String did; 
    private String diagnosis;
    private String prescription;
    private String testDone;
}
