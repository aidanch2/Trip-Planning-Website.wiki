package com.tco.misc;
import com.tco.requests.Place;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;


public class TestHaversineCalculator {

    @Test
    @DisplayName("adelleva: Testing HaversineCalculator Class existence")
    void testHaversineCalculatorExists() {
        HaversineCalculator haversineCalculator = new HaversineCalculator();

        assertNotNull(haversineCalculator, "HaversineCalculator should exist.");
        // assertTrue(haversineCalculator instanceof DistanceCalculator, "HaversineCalculator should implement DistanceCalculator.");
    }

    @Test
    @DisplayName("edwardd: Test HaversineCalculator")
    void testHaversineCalculator(){
        double earthRadius = 6378137;
        
        Place geo1 = new Place("47.4979", "19.0402");  // Budapest
        Place geo2 = new Place("-34.9055", "-56.1851");  // Montevideo
        
        HaversineCalculator haversineCalculator = new HaversineCalculator();

        long distance = haversineCalculator.between(geo1, geo2, earthRadius);

        assertEquals(11832655.0, distance);
    }
    
}
