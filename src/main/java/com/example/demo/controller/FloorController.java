package com.example.demo.controller;

import com.example.demo.model.Floor;
import com.example.demo.service.FloorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/floors")
@CrossOrigin
public class FloorController {

    private final FloorService service;

    public FloorController(FloorService service) {
        this.service = service;
    }

    // ➕ Add Floor
    @PostMapping
    public Floor addFloor(@RequestBody Floor floor) {
        return service.addFloor(floor);
    }

    // 📋 Get All Floors
    @GetMapping
    public List<Floor> getAllFloors() {
        return service.getAllFloors();
    }

    // ❌ Delete Floor
    @DeleteMapping("/{floorId}")
    public String deleteFloor(@PathVariable String floorId) {
        return service.deleteFloor(floorId);
    }
}
