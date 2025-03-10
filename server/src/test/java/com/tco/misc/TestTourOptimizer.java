package com.tco.misc;

import com.tco.requests.Places;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class TestTourOptimizer {
    @Test
    @DisplayName("gilberte: tests TourOptimizer class exists")
    public void testOptimizerClassExists() {
        try{
            Class.forName("com.tco.misc.TourOptimizer");
        } catch (ClassNotFoundException e) {
            fail("TourOptimizer class does not exist");
        }
    }
}
