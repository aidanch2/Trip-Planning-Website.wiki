package com.tco.requests; 

import java.util.HashMap;

import com.tco.misc.GeographicCoordinate;

public class Place extends HashMap<String,String> implements GeographicCoordinate {
    public Double latRadians() {
        return 0.0;
    }

    public Double lonRadians() {
        return 0.0;
    }

    // routine for testing purposes
        // setting up use of lat and lon because the bot was mad it was empty during PR
    public Place(String lat, String lon) {
        this.put("latitude", lat);
        this.put("longitude", lon);
    }

        // default constructor
    public Place() {}
}
