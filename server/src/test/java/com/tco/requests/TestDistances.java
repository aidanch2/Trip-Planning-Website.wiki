package com.tco.requests;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.tco.misc.BadRequestException;



public class TestDistances {
    private Distances distances = new Distances();

    @Test
    @DisplayName("adelleva: Testing a distance when it appears as 0")
    void zeroDistance {
        assertEquals(0L, distances.total(), "The distances selected have produced a sum of 0.");
    }

    @Test
    @DisplayName("adelleva: Testing when there is no distance")
    void emptyDistance {
        assertEquals(0, distances.size(), "No distances have been selected, the list is empty.")
    }

    
}
