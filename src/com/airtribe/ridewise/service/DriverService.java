package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.VehicleType;

import java.util.List;

public interface DriverService {
    Driver registerDriver(String name, VehicleType vehicleType);

    Driver getDriver(String id);

    List<Driver> getAllDrivers();

    List<Driver> getAvailableDrivers();

    void setDriverActive(String id, boolean active);

    void incrementCompletedRides(String id);
}

