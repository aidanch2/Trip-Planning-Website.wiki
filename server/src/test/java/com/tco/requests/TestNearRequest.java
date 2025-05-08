package com.tco.requests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import com.tco.misc.BadRequestException;
import static org.mockito.Mockito.*;

public class TestNearRequest {


    private Place testPlace;
    private Integer testDistance;
    private Double testEarthRadius;
    private String testFormula;
    private Integer testLimit;
    private Places testPlaces;
    private Distances testDistances;

    

    @BeforeEach
    public void setUp() {
        testPlace = new Place("40.57","-105.08");
        testDistance = 50;
        testEarthRadius = 6371.0;
        testFormula = "vincenty";
        testLimit = 10;
        testPlaces = new Places();
        testDistances = new Distances();
    }
    @Test
    @DisplayName("aidanch2 testing NearRequest Class existence")
    public void nearRequestClassExists() {
        try{
        Class.forName("com.tco.requests.NearRequest");
        } catch(ClassNotFoundException e){
            fail("the class com.tco.requests.NearRequest doesent exist");
        }
    }

    @Test
    @DisplayName("edwardd: Test NearRequest constructor initialization")
    public void testConstructorInitialization() {
        NearRequest request = new NearRequest(testPlace, testDistance, testEarthRadius, testFormula, testLimit, testPlaces, testDistances);
        assertNotNull(request);
    }

    @Test
    @DisplayName("edwardd: buildResponse with null place parameter")
    public void testBuildResponseNullPlace() {
        NearRequest request = new NearRequest(null, testDistance, testEarthRadius, testFormula, testLimit, testPlaces, testDistances);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            request.buildResponse();
        });
        
        String expectedMessage = "Required parameters missing for near request";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    @DisplayName("edwardd: Test buildResponse with null earthRadius parameter")
    public void testBuildResponseNullEarthRadius() {
        NearRequest request = new NearRequest(testPlace, testDistance, null, testFormula, testLimit, testPlaces, testDistances);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            request.buildResponse();
        });
        
        String expectedMessage = "Required parameters missing for near request";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    @DisplayName("edwardd: Test buildResponse with null limit parameter")
    public void testBuildResponseNullLimit() {
        NearRequest request = new NearRequest(testPlace, testDistance, testEarthRadius, testFormula, null, testPlaces, testDistances);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            request.buildResponse();
        });
        
        String expectedMessage = "Required parameters missing for near request";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    @DisplayName("edwardd: Test buildResponse behavior with expected BadRequestException")
    public void testBuildResponseBehavior() {
        // Create a NearRequest
        NearRequest request = new NearRequest(testPlace, testDistance, testEarthRadius, 
                                            testFormula, testLimit, testPlaces, testDistances);
        
        // Assert that a BadRequestException is thrown, with no specific message validation
        assertThrows(BadRequestException.class, () -> {
            request.buildResponse();
        }, "Expected buildResponse to throw a BadRequestException");
    }

    @Test
    @DisplayName("edwardd:Test NearRequest with null distance parameter")
    public void testBuildResponseNullDistance() {
        NearRequest request = new NearRequest(testPlace, null, testEarthRadius, testFormula, testLimit, null, null);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            request.buildResponse();
        });
        
        String expectedMessage = "Required parameters missing for near request";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }

}