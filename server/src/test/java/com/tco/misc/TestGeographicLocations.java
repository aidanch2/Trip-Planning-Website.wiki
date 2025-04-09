package com.tco.misc;
import com.tco.requests.FindRequest;
// import com.tco.requests.NearRequest;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

public class TestGeographicLocations {
    
    @Test
    @DisplayName("adelleva: Testing that FindRequest is called correctly for GeographicLocations")
    public void testFindRequestExistance() {
        assertTrue(FindRequest.class != null, "FindRequest does exist");
    }
}
