package com.tco.requests; 

import com.tco.misc.GeographicCoordinate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;


public class TestPlace {
    private Place place;

    @BeforeEach
    public void placeInitalization() {
        place = new Place("29.1694", "102.5003");
    }
    
    @Test
    @DisplayName("adelleva: Testing Place Class existence")
    public void testPlaceExistance() {
        assertNotNull(place, "Place should never not exist");
    }

    @Test
    @DisplayName("edwardd: testing the string to double")
    void testStringToDouble(){
        Double longitudeCoordinates = place.lonRadians();
        Double latitudeCoordinates = place.latRadians();

        assertEquals(longitudeCoordinates, 1.7889, 0.0001);
        assertEquals(latitudeCoordinates, 0.5091, 0.0001);
    }
}