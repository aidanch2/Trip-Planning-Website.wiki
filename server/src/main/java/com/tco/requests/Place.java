package com.tco.requests; 

import java.util.HashMap;
import java.lang.Math;

import com.tco.misc.GeographicCoordinator;

public class Place extends HashMap<String,String> implements GeographicCoordinator {
    public double latRadians() {
        return 0.0;
    }

    public double lonRadians() {
        return 0.0;
    }

    // routine for testing purposes

    public Place(String lat, String lon) {}

    public Place() {}   // default constructor
}
