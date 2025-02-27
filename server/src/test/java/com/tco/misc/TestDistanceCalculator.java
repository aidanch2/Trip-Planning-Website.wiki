package com.tco.misc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.DisplayName;

public class TestDistanceCalculator {
    @Test
    @DisplayName("gilberte testing DistanceCalculator interface existence")
    void interfaceExists(){
        assertAll(
            () -> assertTrue(DistanceCalculator.class.isInterface(), "should be an interface."));
    }
    @Test
    @DisplayName("gilberte testing DistanceCalculator can be implemented")
    void canImplement() {
        class testDistanceCalculator implements DistanceCalculator {
            @Override
            public long between(GeographicCoordinate from, GeographicCoordinate to, double earthRadius){
                return 0;
            }
        }
        DistanceCalculator calc = new testDistanceCalculator();
        assertNotNull(calc, "instance should not be null.");
       
    }


}
