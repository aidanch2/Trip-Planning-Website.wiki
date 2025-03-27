package com.tco.requests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import com.tco.misc.BadRequestException;
import com.tco.requests.TourRequest;
import org.junit.jupiter.api.BeforeEach;
import java.lang.reflect.Field;

public class TestTourRequest {

    private Places places;
    private Double earthRadius;
    private String formula;
    private Double response;
    
    @Test
    @DisplayName("aidanch2 testing TourRequest Class existence")
    public void tourRequestClassExists() {
        try{
        Class.forName("com.tco.requests.TourRequest");
        } catch(ClassNotFoundException e){
            fail("the class com.tco.requests.TourRequest doesent exist");
        }
    }
    
    @BeforeEach
    void beforeEach() {
        places = new Places();
        places.add(new Place("40.5853", "-105.0844"));
        places.add(new Place("40.4233", "-104.7091"));

        earthRadius = 6371.0;
        formula = "vincenty";
        response = 1.5;
    }

    @Test
    @DisplayName("adelleva: Testing that all constructors call properly")
    public void testConstructorCalling() {
        TourRequest tourRequest;
        tourRequest = new TourRequest(places, earthRadius, formula, response, "tour");
        assertNotNull(tourRequest, "TourRequest should not return null");
    }

    @Test
    @DisplayName("edwardd: test BuildResponse method")
    public void testBuildResponse() {
        TourRequest tourRequest = new TourRequest(places, earthRadius, formula, response, "tour");
        
        // Ensure buildResponse executes without throwing an exception
        assertDoesNotThrow(() -> tourRequest.buildResponse(), "buildResponse should not throw an exception");

        // Use reflection to access the private 'places' field after buildResponse is called
        try {
            Field placesField = TourRequest.class.getDeclaredField("places");
            placesField.setAccessible(true);
            Object updatedPlaces = placesField.get(tourRequest);

            assertNotNull(updatedPlaces, "After buildResponse, places should not be null");
            assertTrue(updatedPlaces instanceof Places, "After buildResponse, places should be of type Places");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            fail("Reflection failed: " + e.getMessage());
        }
    }

}
