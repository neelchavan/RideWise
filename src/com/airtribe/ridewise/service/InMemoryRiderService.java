package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryRiderService implements RiderService {
    private final Map<String, Rider> riders = new ConcurrentHashMap<>();

    @Override
    public Rider registerRider(String name) {
        String id = IdGenerator.nextId("rider");
        Rider r = new Rider(id, name);
        riders.put(id, r);
        return r;
    }

    @Override
    public Rider getRider(String id) {
        return riders.get(id);
    }

    @Override
    public List<Rider> getAllRiders() {
        return new ArrayList<>(riders.values());
    }
}

