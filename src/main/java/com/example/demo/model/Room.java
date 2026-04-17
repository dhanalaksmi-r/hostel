package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ROOM")
public class Room {

    @Id
    @Column(name = "ROOM_NO")
    private int roomNo;

    @Column(name = "BED_COUNT")
    private int bedCount;

    @Column(name = "FAN_COUNT")
    private int fanCount;

    @Column(name = "LIGHT_COUNT")
    private int lightCount;

    @Column(name = "ROOM_RENT")
    private double roomRent;

    @Column(name = "FLOOR_ID")
    private String floorId;

    // Getters & Setters

    public int getRoomNo() { return roomNo; }
    public void setRoomNo(int roomNo) { this.roomNo = roomNo; }

    public int getBedCount() { return bedCount; }
    public void setBedCount(int bedCount) { this.bedCount = bedCount; }

    public int getFanCount() { return fanCount; }
    public void setFanCount(int fanCount) { this.fanCount = fanCount; }

    public int getLightCount() { return lightCount; }
    public void setLightCount(int lightCount) { this.lightCount = lightCount; }

    public double getRoomRent() { return roomRent; }
    public void setRoomRent(double roomRent) { this.roomRent = roomRent; }

    public String getFloorId() { return floorId; }
    public void setFloorId(String floorId) { this.floorId = floorId; }
}
