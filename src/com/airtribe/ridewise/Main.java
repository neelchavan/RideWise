package com.airtribe.ridewise;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.service.*;
import com.airtribe.ridewise.strategy.*;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DriverService driverService = new InMemoryDriverService();
        RiderService riderService = new InMemoryRiderService();
        RideService rideService = new InMemoryRideService(riderService, driverService);

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.print("Rider name: ");
                        String rname = scanner.nextLine().trim();
                        Rider r = riderService.registerRider(rname);
                        System.out.println("Registered rider: " + r);
                        break;
                    case "2":
                        System.out.print("Driver name: ");
                        String dname = scanner.nextLine().trim();
                        System.out.print("Vehicle type (SEDAN/HATCHBACK/SUV/BIKE): ");
                        String vt = scanner.nextLine().trim().toUpperCase();
                        VehicleType vehicleType;
                        try {
                            vehicleType = VehicleType.valueOf(vt);
                        } catch (Exception ex) {
                            System.out.println("Invalid vehicle type, defaulting to SEDAN");
                            vehicleType = VehicleType.SEDAN;
                        }
                        Driver d = driverService.registerDriver(dname, vehicleType);
                        System.out.println("Registered driver: " + d);
                        break;
                    case "3":
                        // Improved UX: select rider by index
                        List<Rider> availableRiders = riderService.getAllRiders();
                        if (availableRiders.isEmpty()) {
                            System.out.println("No riders registered. Please register a rider first.");
                            break;
                        }
                        System.out.println("Select rider:");
                        for (int i = 0; i < availableRiders.size(); i++) {
                            System.out.printf("%d) %s\n", i + 1, availableRiders.get(i));
                        }
                        System.out.print("Enter rider number: ");
                        int riderIndex = parseIndex(scanner.nextLine().trim(), availableRiders.size());
                        if (riderIndex < 0) {
                            System.out.println("Invalid selection");
                            break;
                        }
                        String riderId = availableRiders.get(riderIndex).getId();

                        System.out.print("Distance (km): ");
                        int km = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Peak time? (y/n): ");
                        boolean peak = scanner.nextLine().trim().equalsIgnoreCase("y");

                        RideMatchingStrategy matching = chooseMatchingStrategy(scanner);
                        FareStrategy fareStrategy = peak ? new PeakHourFareStrategy() : new DefaultFareStrategy();

                        Ride ride = rideService.requestRide(riderId, km, peak, matching, fareStrategy);
                        System.out.println("Ride requested/assigned: " + ride);
                        System.out.println("Fare: " + ride.getFareReceipt());
                        break;
                    case "4":
                        List<Ride> currentRides = rideService.getAllRides();
                        if (currentRides.isEmpty()) {
                            System.out.println("No rides to complete.");
                            break;
                        }
                        System.out.println("Select ride to complete:");
                        for (int i = 0; i < currentRides.size(); i++) {
                            System.out.printf("%d) %s\n", i + 1, currentRides.get(i));
                        }
                        System.out.print("Enter ride number: ");
                        int rideIndex = parseIndex(scanner.nextLine().trim(), currentRides.size());
                        if (rideIndex < 0) {
                            System.out.println("Invalid selection");
                            break;
                        }
                        String rideId = currentRides.get(rideIndex).getId();
                        rideService.completeRide(rideId);
                        System.out.println("Ride completed: " + rideId);
                        break;
                    case "5":
                        List<Driver> all = driverService.getAllDrivers();
                        System.out.println("Drivers:");
                        all.forEach(System.out::println);
                        break;
                    case "6":
                        List<Rider> riders = riderService.getAllRiders();
                        System.out.println("Riders:");
                        riders.forEach(System.out::println);
                        break;
                    case "7":
                        List<Ride> rides = rideService.getAllRides();
                        System.out.println("Rides:");
                        rides.forEach(System.out::println);
                        break;
                    case "0":
                        System.out.println("Goodbye");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Unknown choice");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== RideWise Menu ===");
        System.out.println("1) Register Rider");
        System.out.println("2) Register Driver");
        System.out.println("3) Request Ride");
        System.out.println("4) Complete Ride");
        System.out.println("5) List Drivers");
        System.out.println("6) List Riders");
        System.out.println("7) List Rides");
        System.out.println("0) Exit");
        System.out.print("Enter choice: ");
    }

    private static RideMatchingStrategy chooseMatchingStrategy(Scanner scanner) {
        System.out.print("Matching strategy (1=Nearest, 2=LeastActive) [1]: ");
        String s = scanner.nextLine().trim();
        if (s.equals("2")) return new LeastActiveDriverStrategy();
        return new NearestDriverStrategy();
    }

    private static int parseIndex(String input, int size) {
        try {
            int v = Integer.parseInt(input);
            if (v < 1 || v > size) return -1;
            return v - 1;
        } catch (Exception e) {
            return -1;
        }
    }
}

