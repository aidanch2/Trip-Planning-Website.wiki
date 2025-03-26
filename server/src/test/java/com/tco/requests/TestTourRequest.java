package com.tco.requests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import com.tco.misc.BadRequestException;
import com.tco.requests.TourRequest;
import org.junit.jupiter.api.BeforeEach;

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
        private TourRequest tourRequest;
        tourRequest = new TourRequest(places, earthRadius, formula, response);
        assertNotNull(tourRequest, "TourRequest should not return null");
    }

}
