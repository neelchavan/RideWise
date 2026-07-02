package test.java.com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.service.InMemoryDriverService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryDriverServiceTest {

    @Test
    public void testRegisterAndGetDriver() {
        InMemoryDriverService svc = new InMemoryDriverService();
        Driver d1 = svc.registerDriver("Alice", VehicleType.SEDAN);
        Driver d2 = svc.registerDriver("Bob", VehicleType.BIKE);

        assertNotNull(d1.getId());
        assertNotNull(d2.getId());

        List<Driver> all = svc.getAllDrivers();
        assertTrue(all.size() >= 2);

        List<Driver> available = svc.getAvailableDrivers();
        assertTrue(available.contains(d1));
        assertTrue(available.contains(d2));
    }

    @Test
    public void testSetActiveAndIncrementCompleted() {
        InMemoryDriverService svc = new InMemoryDriverService();
        Driver d = svc.registerDriver("Charlie", VehicleType.HATCHBACK);

        svc.setDriverActive(d.getId(), false);
        assertFalse(svc.getDriver(d.getId()).isActive());

        // should not appear in available drivers
        assertFalse(svc.getAvailableDrivers().contains(d));

        svc.setDriverActive(d.getId(), true);
        assertTrue(svc.getDriver(d.getId()).isActive());

        int before = svc.getDriver(d.getId()).getCompletedRidesCount();
        svc.incrementCompletedRides(d.getId());
        assertEquals(before + 1, svc.getDriver(d.getId()).getCompletedRidesCount());
    }
}

