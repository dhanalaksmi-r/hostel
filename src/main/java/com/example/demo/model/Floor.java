package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "FLOOR")
public class Floor {

    @Id
    @Column(name = "FLOOR_ID")
    private String floorId;

    @Column(name = "FLOOR_NO")
    private int floorNo;

    @Column(name = "BLOCK_NAME")
    private String blockName;

    // 🔹 Getters and Setters

    public String getFloorId() {
        return floorId;
    }

    public void setFloorId(String floorId) {
        this.floorId = floorId;
    }

    public int getFloorNo() {
        return floorNo;
    }

    public void setFloorNo(int floorNo) {
        this.floorNo = floorNo;
    }

    public String getBlockName() {
        return blockName;
    }

    public void setBlockName(String blockName) {
        this.blockName = blockName;
    }
}

