package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "BLOCK")
public class Block {

    @Id
    @Column(name = "BLOCK_NAME")
    private String blockName;

    @Column(name = "BLOCK_TYPE")
    private String blockType;

    @Column(name = "NO_OF_FLOORS")
    private int noOfFloors;

    @Column(name = "WARDEN_NAME")
    private String wardenName;

    @Column(name = "WARDEN_CONTACT")
    private String wardenContact;

    // 🔹 Getters and Setters

    public String getBlockName() {
        return blockName;
    }

    public void setBlockName(String blockName) {
        this.blockName = blockName;
    }

    public String getBlockType() {
        return blockType;
    }

    public void setBlockType(String blockType) {
        this.blockType = blockType;
    }

    public int getNoOfFloors() {
        return noOfFloors;
    }

    public void setNoOfFloors(int noOfFloors) {
        this.noOfFloors = noOfFloors;
    }

    public String getWardenName() {
        return wardenName;
    }

    public void setWardenName(String wardenName) {
        this.wardenName = wardenName;
    }

    public String getWardenContact() {
        return wardenContact;
    }

    public void setWardenContact(String wardenContact) {
        this.wardenContact = wardenContact;
    }
}
