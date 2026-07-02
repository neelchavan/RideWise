package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDriverService implements DriverService {
    private final Map<String, Driver> drivers = new ConcurrentHashMap<>();

    @Override
    public Driver registerDriver(String name, VehicleType vehicleType) {
        String id = IdGenerator.nextId("driver");
        Driver d = new Driver(id, name, vehicleType);
        drivers.put(id, d);
        return d;
    }

    @Override
    public Driver getDriver(String id) {
        return drivers.get(id);
    }

    @Override
    public List<Driver> getAllDrivers() {
        return new ArrayList<>(drivers.values());
    }

    @Override
    public List<Driver> getAvailableDrivers() {
        List<Driver> res = new ArrayList<>();
        for (Driver d : drivers.values()) {
            if (d.isActive()) res.add(d);
        }
        return res.isEmpty() ? Collections.emptyList() : res;
    }

    @Override
    public void setDriverActive(String id, boolean active) {
        Driver d = drivers.get(id);
        if (d != null) d.setActive(active);
    }

    @Override
    public void incrementCompletedRides(String id) {
        Driver d = drivers.get(id);
        if (d != null) d.incrementCompletedRides();
    }
}

