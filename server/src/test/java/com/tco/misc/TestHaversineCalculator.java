package com.tco.misc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestHaversineCalculator {

    @Test
    void testHaversineCalculatorExists() {
        HaversineCalculator HaversineCalculator = new HaversineCalculator();

        assertNotNull(HaversineCalculator, "HaversineCalculator should exist");
        assertTrue(HaversineCalculator instanceof DistanceCalculator, "HaversineCalculator should implement DistanceCalculator");
    }
}