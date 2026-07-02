package com.airtribe.ridewise.model;

public class Ride {
    private final String id;
    private final Rider rider;
    private Driver driver;
    private RideStatus status;
    private final int distanceKm; // simple distance metric for fare
    private final boolean peakTime;
    private FareReceipt fareReceipt;

    public Ride(String id, Rider rider, int distanceKm, boolean peakTime) {
        this.id = id;
        this.rider = rider;
        this.distanceKm = distanceKm;
        this.peakTime = peakTime;
        this.status = RideStatus.REQUESTED;
    }

    public String getId() {
        return id;
    }

    public Rider getRider() {
        return rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
        this.status = RideStatus.ASSIGNED;
    }

    public RideStatus getStatus() {
        return status;
    }

    public void setStatus(RideStatus status) {
        this.status = status;
    }

    public int getDistanceKm() {
        return distanceKm;
    }

    public boolean isPeakTime() {
        return peakTime;
    }

    public FareReceipt getFareReceipt() {
        return fareReceipt;
    }

    public void setFareReceipt(FareReceipt fareReceipt) {
        this.fareReceipt = fareReceipt;
    }

    @Override
    public String toString() {
        return "Ride{" + "id='" + id + '\'' + ", rider=" + rider + ", driver=" + driver + ", status=" + status + ", distanceKm=" + distanceKm + ", peakTime=" + peakTime + '}';
    }
}

