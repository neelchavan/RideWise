package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryRideService implements RideService {
    private final Map<String, Ride> rides = new ConcurrentHashMap<>();
    private final RiderService riderService;
    private final DriverService driverService;

    public InMemoryRideService(RiderService riderService, DriverService driverService) {
        this.riderService = riderService;
        this.driverService = driverService;
    }

    @Override
    public Ride requestRide(String riderId, int distanceKm, boolean peakTime,
                            RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy) {
        Rider rider = riderService.getRider(riderId);
        if (rider == null) throw new IllegalArgumentException("Unknown rider: " + riderId);

        String rideId = IdGenerator.nextId("ride");
        Ride ride = new Ride(rideId, rider, distanceKm, peakTime);

        List<Driver> candidates = driverService.getAvailableDrivers();
        Driver chosen = matchingStrategy.chooseDriver(ride, candidates);
        if (chosen == null) throw new NoDriverAvailableException("No drivers available for ride: " + rideId);

        ride.setDriver(chosen);
        FareReceipt receipt = fareStrategy.calculateFare(ride);
        ride.setFareReceipt(receipt);

        rides.put(rideId, ride);
        return ride;
    }

    @Override
    public void completeRide(String rideId) {
        Ride ride = rides.get(rideId);
        if (ride == null) throw new IllegalArgumentException("Unknown ride: " + rideId);
        ride.setStatus(com.airtribe.ridewise.model.RideStatus.COMPLETED);
        if (ride.getDriver() != null) {
            driverService.incrementCompletedRides(ride.getDriver().getId());
        }
    }

    @Override
    public Ride getRide(String id) {
        return rides.get(id);
    }

    @Override
    public List<Ride> getAllRides() {
        return new ArrayList<>(rides.values());
    }
}

