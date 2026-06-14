package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;

import java.util.List;

public interface RideMatchingStrategy {
    /**
     * Choose a driver for the given ride from candidates. Implementations should return null
     * or throw an exception if no suitable driver is found.
     */
    Driver chooseDriver(Ride ride, List<Driver> candidates);
}

