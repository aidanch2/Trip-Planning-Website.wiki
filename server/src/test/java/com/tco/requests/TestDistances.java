package com.tco.requests;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TestDistances {
    private Distances distances = new Distances();

    @Test
    @DisplayName("adelleva: Testing a distance when it appears as 0")
    void zeroDistance {
        assertEquals(0L, distances.total(), "There is a distance of 0");
    }


}
