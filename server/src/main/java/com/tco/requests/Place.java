package com.tco.requests; 

import java.util.HashMap;

import com.tco.misc.GeographicCoordinate;

public class Place extends HashMap<String,String> implements GeographicCoordinate {
    public Double latRadians() {
        String lat = this.get("latitude");
        return lat != null ? Math.toRadians(Double.parseDouble(lat)) : 0.0;
    }

    public Double lonRadians() {
        String lon = this.get("longitude");
        return lon != null ? Math.toRadians(Double.parseDouble(lon)) : 0.0;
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
