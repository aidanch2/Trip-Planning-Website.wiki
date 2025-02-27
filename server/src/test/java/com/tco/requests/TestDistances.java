package com.tco.requests;
import com.tco.requests.Distances.java;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;



public class TestDistances {
    private Distances distances = new Distances();

    @Test
    @DisplayName("adelleva: Testing a distance when it appears as 0")
    public void testZeroDistance() {
        assertEquals(0L, distances.total(), "The distances selected have produced a sum of 0.");
    }

    @Test
    @DisplayName("adelleva: Testing when there is no distance")
    public void testEmptyDistance() {
        assertEquals(0, distances.size(), "No distances have been selected, the list is empty.");
    }

    @Test
    @DisplayName("adelleva: Testing when there is only a single distance added")
    public void testSingularDistance() {
        distances.add(10328L);
        assertEquals(1, distances.size());
        assertEquals(10328L, distances.total());
    }

    @Test
    @DisplayName("adelleva: Testing with numerous distances")
    public void testNumerousDistances() {
        distances.add(10328L);
        distances.add(204L);
        distances.add(11L);
        distances.add(3L);
        distances.add(181292L);
        assertEquals(5, distances.size());
        assertEquals(191838L, distances.total());
    }
}
