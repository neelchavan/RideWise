package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;

/**
 * Peak hour strategy multiplies the default fare by a peak multiplier.
 */
public class PeakHourFareStrategy implements FareStrategy {
    private final FareStrategy delegate = new DefaultFareStrategy();
    private final double peakMultiplier = 1.5;

    @Override
    public FareReceipt calculateFare(Ride ride) {
        FareReceipt base = delegate.calculateFare(ride);
        double amount = base.getAmount() * peakMultiplier;
        String breakdown = base.getBreakdown() + String.format(" | peakMultiplier=%.2f", peakMultiplier);
        return new FareReceipt(base.getRideId(), amount, breakdown);
    }
}

