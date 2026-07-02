package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;

import java.util.List;

public interface RideService {
    Ride requestRide(String riderId, int distanceKm, boolean peakTime,
                     RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy);

    void completeRide(String rideId);

    Ride getRide(String id);

    List<Ride> getAllRides();
}

