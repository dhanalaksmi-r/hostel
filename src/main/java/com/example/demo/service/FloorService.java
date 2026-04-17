package com.example.demo.service;

import com.example.demo.model.Floor;
import com.example.demo.repository.FloorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FloorService {

    private final FloorRepository repo;

    public FloorService(FloorRepository repo) {
        this.repo = repo;
    }

    // ➕ Add Floor
    public Floor addFloor(Floor floor) {
        return repo.save(floor);
    }

    // 📋 Get All Floors
    public List<Floor> getAllFloors() {
        return repo.findAll();
    }

    // ❌ Delete Floor
    public String deleteFloor(String floorId) {
        repo.deleteById(floorId);
        return "Floor deleted successfully";
    }
}
