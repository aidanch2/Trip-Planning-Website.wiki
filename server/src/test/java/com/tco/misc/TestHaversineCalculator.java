
package com.tco.misc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;


public class TestHaversineCalculator {

    @Test
    @DisplayName("adelleva testing HaversineCalculator Class existence")
    void testHaversineCalculatorExists() {
        HaversineCalculator haversineCalculator = new HaversineCalculator();

        assertNotNull(haversineCalculator, "HaversineCalculator should exist.");
        // assertTrue(haversineCalculator instanceof DistanceCalculator, "HaversineCalculator should implement DistanceCalculator.");
    }
}
