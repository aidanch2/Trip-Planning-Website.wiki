package com.tco.misc;

import com.tco.requests.Place;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestCosinesCalculator {
    double earthRadius = 6371; 
    Place newYork = new Place ("40.71","74.01");
    Place sydney = new Place ("-33.87","-151.21");
    long distanceNYSydney = 15988;
    CosinesCalculator testCalculator;

    @BeforeEach
    public void setTestCalculator(){
        testCalculator = new CosinesCalculator();
    }

    @Test
    @DisplayName("laurena0 : testing distance from between for 0 distance")
    void TestCosinesCalculator_between_min(){
        long distance = testCalculator.between(newYork,newYork,earthRadius);
        assertEquals(0L,distance);
    }

    @Test
    @DisplayName("laurena0 : testing distance from between for NY to Sydney")
    void TestCosinesCalculator_between_max(){
        
        long distance = testCalculator.between(newYork,sydney,earthRadius);
        assertEquals(distanceNYSydney, distance);
        
    }






}
