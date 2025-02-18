package com.tco.misc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestDistanceCalculator {
    @Test
    void interfaceExists(){
        assertAll(
            () -> assertTrue(DistanceCalculator.class.isInterface(), "should be an interface."));
    }
}
