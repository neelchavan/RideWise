package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;

import java.util.List;

/**
 * Picks the active driver with the least completed rides (to balance workload).
 */
public class LeastActiveDriverStrategy implements RideMatchingStrategy {
    @Override
    public Driver chooseDriver(Ride ride, List<Driver> candidates) {
        if (candidates == null || candidates.isEmpty()) return null;
        Driver best = null;
        for (Driver d : candidates) {
            if (!d.isActive()) continue;
            if (best == null || d.getCompletedRidesCount() < best.getCompletedRidesCount()) {
                best = d;
            }
        }
        return best;
    }
}

