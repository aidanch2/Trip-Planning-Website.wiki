package com.tco.misc;
import com.tco.requests.FindRequest;
import com.tco.requests.NearRequest;
import com.tco.requests.Places;
import com.tco.requests.Place;
import com.tco.requests.Distances;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

public class TestGeographicLocations {
    
    @Test
    @DisplayName("adelleva: Testing that FindRequest is called correctly for GeographicLocations")
    public void testFindRequestExistance() {
        assertTrue(FindRequest.class != null, "FindRequest does exist");
    }

    @Test
    @DisplayName("adelleva: Testing that the found method works with empty values")
    public void testFoundMethod() throws Exception {
        GeographicLocations foundTest = new GeographicLocations(3959.0, "vincenty");
        assertThrows(BadRequestException.class, () -> { 
            foundTest.found(null, null, null);
        });
    }

    @Test
    @DisplayName("gilberte: Testing distances method works correctly")
    public void testDistancesMethod() throws BadRequestException{

        GeographicLocations geographicLocations = new GeographicLocations(6371, "vincenty");
        Places places = new Places();

        Place newYork =  new Place("40.7128", "-74.0060");
        Place newOrleans = new Place("29.9509", "-90.0758");
        places.add(newOrleans);

        Distances distances = geographicLocations.distances(newYork, places);
        assertEquals(1, distances.size(), "Size of distances should be one");

    }

    @Test
    @DisplayName("gilberte: Testing near method invalid distance")
    public void testInvalidDistanceNear() throws BadRequestException{
        GeographicLocations geographicLocations = new GeographicLocations(6371, "vincenty");

        Place place = new Place("40.7128", "-74.0060");
        assertThrows(BadRequestException.class, () -> {
            geographicLocations.near(place, -10.0, 6371.0, "vincenty", 5);
        });
       
    }

    @Test
    @DisplayName("gilberte: Testing that the find method works with empty values")
    public void testFindMethodNull() throws Exception {
        GeographicLocations findTest = new GeographicLocations(3959.0, "vincenty");
        assertThrows(BadRequestException.class, () -> { 
            findTest.find(null, null, null, null);
        });
    }

    @Test
    @DisplayName("adelleva: Testing distances method with no places")
    public void testEmptyPlacesDistances() throws BadRequestException {
        GeographicLocations newLocation = new GeographicLocations(3959.0, "vincenty");
        Place denver = new Place("39.7392", "-104.9903");
        Places emptyPlaces = new Places();

        Distances distances = newLocation.distances(denver, emptyPlaces);
        assertEquals(0, distances.size(), "Places list is empty.");
    }

}
