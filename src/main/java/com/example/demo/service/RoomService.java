package com.example.demo.service;

import com.example.demo.model.Room;
import com.example.demo.repository.RoomRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepo;
    private final StudentRepository studentRepo;

    public RoomService(RoomRepository roomRepo, StudentRepository studentRepo) {
        this.roomRepo = roomRepo;
        this.studentRepo = studentRepo;
    }

    // ➕ Add Room
    public Room addRoom(Room room) {
        return roomRepo.save(room);
    }

    // 📋 Get All Rooms
    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    // ❌ Delete Room
    public String deleteRoom(int roomNo) {

        int count = studentRepo.countByRoomNo(roomNo);

        if (count > 0) {
            return "Cannot delete: Room has students";
        }

        roomRepo.deleteById(roomNo);
        return "Room deleted successfully";
    }

    // 📊 Available Rooms
    public List<Room> getAvailableRooms() {
        return roomRepo.findAll().stream()
                .filter(room -> studentRepo.countByRoomNo(room.getRoomNo()) < room.getBedCount())
                .toList();
    }
}
