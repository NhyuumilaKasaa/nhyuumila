package com.HospitalManagementSystem.HospitalManagementSystem.Service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Room;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.RoomRepository;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    public Room getRoomByRoomNum(int roomNum) {
        return roomRepository.findByRoomNum(roomNum);
    }

}
