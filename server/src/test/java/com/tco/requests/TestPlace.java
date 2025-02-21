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
    @DisplayName("adelleva testing Place Class existence")
    public void testPlaceExistance() {
        assertNotNull(place, "Place should never not exist");
    }
}