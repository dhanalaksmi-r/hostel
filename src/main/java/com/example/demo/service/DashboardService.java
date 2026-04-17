package com.example.demo.service;

import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final StudentRepository studentRepo;
    private final RoomRepository roomRepo;

    public DashboardService(StudentRepository studentRepo, RoomRepository roomRepo) {
        this.studentRepo = studentRepo;
        this.roomRepo = roomRepo;
    }

    public Map<String, Object> getStats() {

        long totalStudents = studentRepo.count();
        long totalRooms = roomRepo.count();

        long availableRooms = roomRepo.findAll().stream()
                .filter(room -> studentRepo.countByRoomNo(room.getRoomNo()) < room.getBedCount())
                .count();

        long occupiedRooms = totalRooms - availableRooms;

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", totalStudents);
        stats.put("totalRooms", totalRooms);
        stats.put("availableRooms", availableRooms);
        stats.put("occupiedRooms", occupiedRooms);

        return stats;
    }
}
