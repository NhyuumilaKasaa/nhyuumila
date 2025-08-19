package com.HospitalManagementSystem.HospitalManagementSystem.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class DoctorDto {
    private String did;
    private String dname;
    private String department;
    private String dcontact;
    private String dstatus;
    private String availableDays;
}
