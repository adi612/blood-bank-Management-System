package com.example.blood.bank.management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BloodStock {
    @Id
    private String bloodGroup; // e.g., "A+", "O-"
    private int unitsAvailable;

    public BloodStock() {
    }

    public BloodStock(String bloodGroup, int unitsAvailable) {
        this.bloodGroup = bloodGroup;
        this.unitsAvailable = unitsAvailable;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public int getUnitsAvailable() {
        return unitsAvailable;
    }

    public void setUnitsAvailable(int unitsAvailable) {
        this.unitsAvailable = unitsAvailable;
    }
}
