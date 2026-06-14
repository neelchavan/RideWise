package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;

import java.util.List;

/**
 * Simple nearest-driver strategy. Since this toy project doesn't have coordinates,
 * this strategy picks the first active driver in the candidate list.
 */
public class NearestDriverStrategy implements RideMatchingStrategy {
    @Override
    public Driver chooseDriver(Ride ride, List<Driver> candidates) {
        if (candidates == null || candidates.isEmpty()) return null;
        for (Driver d : candidates) {
            if (d.isActive()) return d;
        }
        return null;
    }
}

