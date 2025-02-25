package com.tco.requests; 

import org.junit.jupiter.api.DisplayName;
import com.tco.misc.GeographicCoordinate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class TestPlaces {
    

    @Test
    @DisplayName("edwardd: testing adding places to Places object")
    void addPlace() {
        Place geo1 = new Place("47.4979", "19.0402");
        Place geo2 = new Place("-34.9055", "-56.1851");
        Places places_ArrayList = new Places();
    
        places_ArrayList.add(geo1);
        places_ArrayList.add(geo2);
        
        // Get the first place (geo1)
        Place retrievedGeo1 = places_ArrayList.get(0);
        String geo1Lat = retrievedGeo1.get("latitude");
        String geo1Lon = retrievedGeo1.get("longitude");
        
        // Get the second place (geo2)
        Place retrievedGeo2 = places_ArrayList.get(1);
        String geo2Lat = retrievedGeo2.get("latitude");
        String geo2Lon = retrievedGeo2.get("longitude");
        
        // Assert that the retrieved values match what we put in
        assertEquals("47.4979", geo1Lat);
        assertEquals("19.0402", geo1Lon);
        assertEquals("-34.9055", geo2Lat);
        assertEquals("-56.1851", geo2Lon);
    }
}
