package com.vehicle;

public class Vehicle {
    private int id;
    private String registrationNumber;
    private String ownerName;
    private String vehicleType;
    private String model;

    public Vehicle() {}

    public Vehicle(String registrationNumber, String ownerName, String vehicleType, String model) {
        this.registrationNumber = registrationNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.model = model;
    }

    public Vehicle(int id, String registrationNumber, String ownerName, String vehicleType, String model) {
        this.id = id;
        this.registrationNumber = registrationNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.model = model;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    @Override
    public String toString() {
        return String.format("ID: %d | Reg: %s | Owner: %s | Type: %s | Model: %s", 
                             id, registrationNumber, ownerName, vehicleType, model);
    }
}
