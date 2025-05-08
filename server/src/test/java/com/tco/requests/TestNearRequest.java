package com.tco.requests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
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
    
}