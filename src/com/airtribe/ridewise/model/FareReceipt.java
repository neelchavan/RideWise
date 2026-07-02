package com.airtribe.ridewise.model;

public class FareReceipt {
    private final String rideId;
    private final double amount;
    private final String breakdown;

    public FareReceipt(String rideId, double amount, String breakdown) {
        this.rideId = rideId;
        this.amount = amount;
        this.breakdown = breakdown;
    }

    public String getRideId() {
        return rideId;
    }

    public double getAmount() {
        return amount;
    }

    public String getBreakdown() {
        return breakdown;
    }

    @Override
    public String toString() {
        return "FareReceipt{" + "rideId='" + rideId + '\'' + ", amount=" + amount + ", breakdown='" + breakdown + '\'' + '}';
    }
}

