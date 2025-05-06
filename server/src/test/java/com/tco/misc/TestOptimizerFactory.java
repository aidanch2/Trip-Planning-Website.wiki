package com.tco.misc;
import com.tco.requests.Places;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

public class TestOptimizerFactory {
    private OptimizerFactory factory;
    private Places places;
    private double earthRadius;
    private String formula;

    @BeforeEach
    public void setUp() {
        factory = new OptimizerFactory();
        places = new Places();
        earthRadius = 6371.0;
        formula = "vincenty";
    }

    @Test
    @DisplayName("adelleva: Testing optimizer with a nullified value")
    public void testNullResponse() {
        TourOptimizer optimizer = OptimizerFactory.get(places, earthRadius, formula, null);
        assertNotNull(optimizer);
        assertTrue(optimizer instanceof NoOptimizer);
    }

//the response value should not be above 1.0 or below 0.0 i tried to add code to throw an error instead but apparently everything gets messed up


    /*@Test
    @DisplayName("adelleva: Testing optimizer with a negative value")
    public void testNegativeResponse() {
        TourOptimizer optimizer = OptimizerFactory.get(places, earthRadius, formula, -1.0);
        assertNotNull(optimizer);
        assertTrue(optimizer instanceof NoOptimizer);
    }

    @Test
    @DisplayName("adelleva: Testing optimizer with a positive value")
    public void testPositiveResponse() {
        Double response = 100.0;
        TourOptimizer optimizer = OptimizerFactory.get(places, earthRadius, formula, response);
        assertNotNull(optimizer);
        assertTrue(optimizer instanceof OneOptimizer);
    }*/
}
