package com.HospitalManagementSystem.HospitalManagementSystem.Dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class BillDto {
    private Long bid;
    private Long pid;
    private Long totalAmount;
    private String paidStatus;
    private LocalDateTime paidDate;
}
