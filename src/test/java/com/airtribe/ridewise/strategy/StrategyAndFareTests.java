package test.java.com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.LeastActiveDriverStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.PeakHourFareStrategy;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StrategyAndFareTests {

    @Test
    public void nearestStrategyPicksFirstActive() {
        NearestDriverStrategy s = new NearestDriverStrategy();
        List<Driver> list = new ArrayList<>();
        list.add(new Driver("d1", "A", VehicleType.SUV));
        Driver inactive = new Driver("d2", "B", VehicleType.BIKE);
        inactive.setActive(false);
        list.add(inactive);

        Ride ride = new Ride("r1", new Rider("rid", "R"), 5, false);
        Driver chosen = s.chooseDriver(ride, list);
        assertNotNull(chosen);
        assertEquals("d1", chosen.getId());
    }

    @Test
    public void leastActivePicksLowestCompleted() {
        LeastActiveDriverStrategy s = new LeastActiveDriverStrategy();
        List<Driver> list = new ArrayList<>();
        Driver a = new Driver("a", "A", VehicleType.HATCHBACK);
        Driver b = new Driver("b", "B", VehicleType.SEDAN);
        b.incrementCompletedRides();
        b.incrementCompletedRides();
        list.add(a);
        list.add(b);

        Ride ride = new Ride("r2", new Rider("rid2", "R2"), 3, false);
        Driver chosen = s.chooseDriver(ride, list);
        assertNotNull(chosen);
        assertEquals("a", chosen.getId());
    }

    @Test
    public void defaultFareCalculatesBasePlusPerKm() {
        DefaultFareStrategy s = new DefaultFareStrategy();
        Ride r = new Ride("ride-x", new Rider("rid-x", "X"), 2, false);
        FareReceipt f = s.calculateFare(r);
        assertNotNull(f);
        // base 50 + perKm(10) * 2 => 70
        assertEquals(70.0, f.getAmount(), 0.0001);
        assertTrue(f.getBreakdown().contains("base="));
    }

    @Test
    public void peakFareMultipliesBase() {
        PeakHourFareStrategy s = new PeakHourFareStrategy();
        Ride r = new Ride("ride-peak", new Rider("rid-p", "P"), 4, true);
        FareReceipt f = s.calculateFare(r);
        assertNotNull(f);
        // default amount = 50 + 10*4 = 90 => peak 1.5 * 90 = 135
        assertEquals(135.0, f.getAmount(), 0.0001);
        assertTrue(f.getBreakdown().contains("peakMultiplier"));
    }
}

