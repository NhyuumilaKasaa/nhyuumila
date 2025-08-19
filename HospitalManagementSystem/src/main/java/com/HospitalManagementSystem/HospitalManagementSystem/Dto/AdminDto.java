package com.HospitalManagementSystem.HospitalManagementSystem.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class AdminDto {
    private Long aId;
    private String username;
    private String password;
    private String role;
    private String department;
}
