package com.airtribe.ridewise.model;

public class Driver {
    private final String id;
    private final String name;
    private final VehicleType vehicleType;
    private boolean active;
    private int completedRidesCount;

    public Driver(String id, String name, VehicleType vehicleType) {
        this.id = id;
        this.name = name;
        this.vehicleType = vehicleType;
        this.active = true;
        this.completedRidesCount = 0;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getCompletedRidesCount() {
        return completedRidesCount;
    }

    public void incrementCompletedRides() {
        this.completedRidesCount++;
    }

    @Override
    public String toString() {
        return "Driver{" + "id='" + id + '\'' + ", name='" + name + '\'' + ", vehicleType=" + vehicleType + ", active=" + active + '}';
    }
}

