package com.HospitalManagementSystem.HospitalManagementSystem.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Room;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    Room findByRoomNum(int roomNum);
}
