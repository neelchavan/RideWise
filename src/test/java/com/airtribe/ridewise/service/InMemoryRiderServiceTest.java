package test.java.com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.service.InMemoryRiderService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryRiderServiceTest {

    @Test
    public void testRegisterAndGetRider() {
        InMemoryRiderService svc = new InMemoryRiderService();
        Rider r = svc.registerRider("Diana");

        assertNotNull(r.getId());
        assertEquals("Diana", r.getName());

        Rider fetched = svc.getRider(r.getId());
        assertNotNull(fetched);
        assertEquals(r.getId(), fetched.getId());
    }
}

