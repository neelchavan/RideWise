package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;

import java.util.List;

public interface RiderService {
    Rider registerRider(String name);

    Rider getRider(String id);

    List<Rider> getAllRiders();
}

