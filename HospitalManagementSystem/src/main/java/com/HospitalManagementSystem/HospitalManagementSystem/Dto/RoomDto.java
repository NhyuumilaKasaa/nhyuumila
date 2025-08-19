package com.HospitalManagementSystem.HospitalManagementSystem.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class RoomDto {
   private Long rId;
   private Long roomNum;
   private String roomType;
   private String roomStatus;
}
