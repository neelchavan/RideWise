package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.util.IdGenerator;

public class DefaultFareStrategy implements FareStrategy {
    private final double baseFare = 50.0;
    private final double perKm = 10.0;

    @Override
    public FareReceipt calculateFare(Ride ride) {
        int d = Math.max(0, ride.getDistanceKm());
        double amount = baseFare + perKm * d;
        String breakdown = String.format("base=%.2f + perKm=%.2f * distance=%dkm", baseFare, perKm, d);
        return new FareReceipt(IdGenerator.nextId("fare"), amount, breakdown);
    }
}

