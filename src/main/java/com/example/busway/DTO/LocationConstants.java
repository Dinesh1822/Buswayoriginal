package com.example.busway.DTO;

public class LocationConstants {

    // PHASE 1: DB filter radius (km)
    public static final double SEARCH_RADIUS_KM = 2.0;

    // PHASE 3: Auto select stop if within (meters)
    public static final double AUTO_SELECT_DISTANCE_METERS = 300;

    // Max stops to check with routing API
    public static final int MAX_STOPS = 10;
}

