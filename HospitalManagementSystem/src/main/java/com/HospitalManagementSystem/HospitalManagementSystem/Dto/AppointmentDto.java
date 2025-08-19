package com.HospitalManagementSystem.HospitalManagementSystem.Dto;

import java.time.LocalDateTime;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class AppointmentDto {
    private Long apid;
    private Long pid;
    private String pname;
    private String did;
    private LocalDateTime appointmentDate;
    private LocalTime appointmentTime;
    private String appstatus;

}
