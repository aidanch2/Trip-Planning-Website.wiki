package com.tco.misc;
import java.util.List;

import com.tco.misc.BadRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;


import static org.junit.jupiter.api.Assertions.*;


public class TestCalculatorFactory {
    private CalculatorFactory factory;
    @BeforeEach
    public void setUp() {
        factory = new CalculatorFactory();
    }

    @Test
    @DisplayName("gilberte: test get() vincenty") 
    public void TestGetVincentyCalculator() throws BadRequestException {
        DistanceCalculator calculator = factory.get("vincenty");
        assertNotNull(calculator, "Calculators should not be null");
    }

    @Test
    @DisplayName("gilberte: test get() haversine") 
    public void TestGetHaversineCalculator() throws BadRequestException {
        DistanceCalculator calculator = factory.get("haversine");
        assertNotNull(calculator, "Calculators should not be null");
    }
    @Test
    @DisplayName("gilberte: test get() cosines") 
    public void TestGetCosineCalculator() throws BadRequestException {
        DistanceCalculator calculator = factory.get("cosines");
        assertNotNull(calculator, "Calculators should not be null");
    }
    @Test
    @DisplayName("gilberte: test get() null") 
    public void TestGetNull() throws BadRequestException {
        DistanceCalculator calculator = factory.get(null);
        assertTrue(calculator instanceof VincentyCalculator);
    }

    @Test
    @DisplayName("gilberte: test supported() is not null") 
    public void TestSupportedNotNull() {
        List<String> supported = factory.supported();
        assertNotNull(supported, "List should not be null");
    }
    @Test
    @DisplayName("gilberte: test supported() contains the calculators") 
    public void TestSupportedContainsCalculators() {
        List<String> supported = factory.supported();
        assertTrue(supported.contains("vincenty"), "supported should contain vincenty");
        assertTrue(supported.contains("haversine"), "supported should contain haversine");
        assertTrue(supported.contains("cosines"), "supported should contain cosines");
    }
}
