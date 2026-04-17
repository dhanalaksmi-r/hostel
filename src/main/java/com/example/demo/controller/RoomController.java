package com.example.demo.controller;

import com.example.demo.model.Room;
import com.example.demo.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/rooms")
@CrossOrigin
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    // ➕ Add Room
    @PostMapping
    public Room addRoom(@RequestBody Room room) {
        return service.addRoom(room);
    }

    // 📋 Get All Rooms
    @GetMapping
    public List<Room> getRooms() {
        return service.getAllRooms();
    }

    // ❌ Delete Room
    @DeleteMapping("/{roomNo}")
    public String deleteRoom(@PathVariable int roomNo) {
        return service.deleteRoom(roomNo);
    }

    // 📊 Available Rooms
    @GetMapping("/available")
    public List<Room> availableRooms() {
        return service.getAvailableRooms();
    }
}
