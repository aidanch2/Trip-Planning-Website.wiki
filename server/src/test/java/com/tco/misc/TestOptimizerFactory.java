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

    public Places createPlaces(int size) {
        Places places = new Places();
        for (int i = 0; i < size; i++) {
            places.add(null); // dummy data
        }
        return places;
    }

    @Test
    @DisplayName("adelleva: Testing optimizer with a nullified value")
    public void testNullResponse() {
        TourOptimizer optimizer = OptimizerFactory.get(places, earthRadius, formula, null);
        assertNotNull(optimizer);
        assertTrue(optimizer instanceof NoOptimizer);
    }

    @Test
    @DisplayName("aidanch2: testing NoOpt Choice")
    public void testNoOptimizerWhenTooManyPlaces() {
        Places places = createPlaces(801);
        TourOptimizer optimizer = OptimizerFactory.get(places, 3959.0, "vincenty", 1.0);
        assertTrue(optimizer instanceof NoOptimizer, "Expected NoOptimizer for n > 800");
    }

    @Test
    @DisplayName("aidanch2: testing OneOpt Choice")
    public void testOneOptChoice() {
        Places places = createPlaces(650);
        TourOptimizer optimizer = OptimizerFactory.get(places, 3959.0, "vincenty", 1.0);
        assertTrue(optimizer instanceof OneOptimizer, "Expected OneOptimizer for n = 650");
    }


    @Test
    @DisplayName("aidanch2: testing twoOpt Choice")
    public void testtwoOptChoice() {
        Places places = createPlaces(400);
        TourOptimizer optimizer = OptimizerFactory.get(places, 3959.0, "vincenty", 1.0);
        assertTrue(optimizer instanceof TwoOptimizer, "Expected TwoOptimizer for n = 400");
    }

    @Test
    @DisplayName("aidanch2: testing ThreeOpt Choice")
    public void testThreeOptChoice() {
        Places places = createPlaces(30);
        TourOptimizer optimizer = OptimizerFactory.get(places, 3959.0, "vincenty", 1.0);
        assertTrue(optimizer instanceof ThreeOptimizer, "Expected ThreeOptimizer for n = 30");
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
