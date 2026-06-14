package test.java.com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.service.InMemoryDriverService;
import com.airtribe.ridewise.service.InMemoryRideService;
import com.airtribe.ridewise.service.InMemoryRiderService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.LeastActiveDriverStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryRideServiceTest {

    @Test
    public void testRequestRideSuccessAndComplete() {
        InMemoryRiderService riderSvc = new InMemoryRiderService();
        InMemoryDriverService driverSvc = new InMemoryDriverService();
        InMemoryRideService rideSvc = new InMemoryRideService(riderSvc, driverSvc);

        Rider rider = riderSvc.registerRider("Eve");
        Driver driver = driverSvc.registerDriver("Frank", VehicleType.SEDAN);

        Ride ride = rideSvc.requestRide(rider.getId(), 10, false, new NearestDriverStrategy(), new DefaultFareStrategy());
        assertNotNull(ride);
        assertEquals(rider.getId(), ride.getRider().getId());
        assertNotNull(ride.getDriver());
        assertEquals(com.airtribe.ridewise.model.RideStatus.ASSIGNED, ride.getStatus());
        FareReceipt receipt = ride.getFareReceipt();
        assertNotNull(receipt);

        String id = ride.getId();
        rideSvc.completeRide(id);
        Ride finished = rideSvc.getRide(id);
        assertEquals(com.airtribe.ridewise.model.RideStatus.COMPLETED, finished.getStatus());
        // driver completed rides should be incremented
        assertTrue(driverSvc.getDriver(driver.getId()).getCompletedRidesCount() >= 1);
    }

    @Test
    public void testRequestRideNoDriverThrows() {
        InMemoryRiderService riderSvc = new InMemoryRiderService();
        InMemoryDriverService driverSvc = new InMemoryDriverService();
        InMemoryRideService rideSvc = new InMemoryRideService(riderSvc, driverSvc);

        Rider r = riderSvc.registerRider("Gina");
        Driver d = driverSvc.registerDriver("Hank", VehicleType.BIKE);
        // make driver inactive so no available drivers
        driverSvc.setDriverActive(d.getId(), false);

        assertThrows(NoDriverAvailableException.class, () ->
                rideSvc.requestRide(r.getId(), 5, false, new LeastActiveDriverStrategy(), new DefaultFareStrategy())
        );
    }

    @Test
    public void testRequestRideUnknownRiderThrows() {
        InMemoryRiderService riderSvc = new InMemoryRiderService();
        InMemoryDriverService driverSvc = new InMemoryDriverService();
        InMemoryRideService rideSvc = new InMemoryRideService(riderSvc, driverSvc);

        assertThrows(IllegalArgumentException.class, () ->
                rideSvc.requestRide("non-existent", 3, false, new NearestDriverStrategy(), new DefaultFareStrategy())
        );
    }
}

