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

    @Test
    @DisplayName("adelleva: Testing that a different formula works")
    public void testFormula() {
        TourRequest tourRequest = new TourRequest(places, earthRadius, "haversine", response, "tour");
        assertDoesNotThrow(() -> tourRequest.buildResponse(), "Build response should work with different formualas");
    }

    @Test
    @DisplayName("adelleva: testing that EarthRadius is not null")
    public void testEarthRadius() {
        TourRequest tourRequest = new TourRequest(places, null, "haversine", response, "tour");
        assertThrows(NullPointerException.class, () -> tourRequest.buildResponse(), "NullPointerException expected when there is a null value for earth radius");
    }

    @Test
    @DisplayName("adelleva: testing build response with one place")
    public void testOnePlace() {
        Places onePlace = new Places();
        onePlace.add(new Place("40.5853", "-105.0844"));

        TourRequest tourRequest = new TourRequest(onePlace, earthRadius, formula, response, "tour");

        try {
            tourRequest.buildResponse();
        } catch (BadRequestException e) {
            fail("TourRequest's buildResponse threw a BadRequestException" + e.getMessage());
        }

        try {
            Field placesField = TourRequest.class.getDeclaredField("places");
            placesField.setAccessible(true);
            Places returnPlaces = (Places) placesField.get(tourRequest);

            assertEquals(1, returnPlaces.size(), "Places should only be one after being optimized");
            assertEquals(onePlace.get(0), returnPlaces.get(0), "There should only be one place");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            fail("Reflection failed: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("adelleva: test optiminization")
    public void testOptimization() {
        Places newList = new Places();
        // 8 places, there should be 8 before and after optimization
        newList.add(new Place("40.5853", "-105.0844"));
        newList.add(new Place("-40.4233", "-104.7091"));
        newList.add(new Place("40.5853", "105.0844"));
        newList.add(new Place("-40.4233", "104.7091"));
        newList.add(new Place("-40.5853", "-105.0844"));
        newList.add(new Place("40.4233", "104.7091"));
        newList.add(new Place("-40.5853", "105.0844"));
        newList.add(new Place("40.4233", "-104.7091"));

        Places originalList = new Places();
        for (int i = 0; i < newList.size(); i++) {
            originalList.add(newList.get(i));
        }

        TourRequest tourRequest = new TourRequest(newList, earthRadius, formula, 2.0, "tour");
        try {
            tourRequest.buildResponse();
        } catch (BadRequestException e) {
            fail("TourRequest's buildResponse threw a BadRequestException" + e.getMessage());
        }
        // checks that the order of the places is changed during optimization
        try {
            Field placesField = TourRequest.class.getDeclaredField("places");
            placesField.setAccessible(true);
            Places optimizedPlaces = (Places) placesField.get(tourRequest);

            assertEquals(originalList.size(), optimizedPlaces.size(), "The number of places should be equal before and after optimization");
            boolean orderChanged = false;
            for (int i = 0; i < originalList.size(); i++) {
                if (!originalList.get(i).equals(optimizedPlaces.get(i))) {
                    orderChanged = true;
                    break;
                }
            }
            assertTrue(orderChanged, "The order of the places should change the order");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            fail("Reflection failed: " + e.getMessage());
        }

    }

}
