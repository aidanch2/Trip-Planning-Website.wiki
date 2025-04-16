package com.tco.requests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import com.tco.misc.BadRequestException;
import org.junit.jupiter.api.BeforeEach;
import java.lang.reflect.Field;

public class TestFindRequest {

    @BeforeEach setup(){
        match = "Denver";
        type = new ArrayList<>();
        type.add("city");
        where = new ArrayList<>();
        where.add("United States");
        limit = 5;
        places = new Places();
        FindRequest = new FindRequest(match, type, where, limit, 0, places);
    }

    @Test
    @DisplayName("gilberte testing FindRequest Class existence")
    public void tourRequestClassExists() {
        try{
        Class.forName("com.tco.requests.FindRequest");
        } catch(ClassNotFoundException e){
            fail("the class com.tco.requests.FindRequest doesent exist");
        }
    }

    @Test
    @DisplayName("edwardd Test BuildResponse with null match. Should be able to handle null values without breaking.")
    public void testBuildResponseWithNullMatch() throws BadRequestException{
        findRequest = new FindRequest(null, type, where, 5, null, new Places());

        try {
            findRequest.buildResponse();
        }
        catch(BadRequestException e) {
            fail("BuildResponse should handle null match parameter");
        }
    }
    
    @Test
    @DisplayName("edwardd Test BuildResponse with null places")
    public void testBuildResponseWithNullPlaces() throws BadRequestException {
        findRequest = new FindRequest("Denver", type, where, 5, null, null);
        
        try {
            findRequest.buildResponse();
            
            java.lang.reflect.Field placesField = FindRequest.class.getDeclaredField("places");
            placesField.setAccessible(true);
            Places placesValue = (Places) placesField.get(findRequest);
            
            assertNotNull(placesValue, 
                "Places should be initialized if it was null");
        } catch (Exception e) {
            fail("Exception occurred during test: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("edwardd Test BuildResponse with zero limit")
    public void testBuildResponseWithZeroLimit() throws BadRequestException {
        findRequest = new FindRequest("Denver", type, where, 0, null, new Places());
        
        try {
            findRequest.buildResponse();

            java.lang.reflect.Field placesField = FindRequest.class.getDeclaredField("places");
            placesField.setAccessible(true);
            Places placesValue = (Places) placesField.get(findRequest);
            
            assertTrue(placesValue.isEmpty(), 
                "Places should be empty when limit is zero");
        } catch (Exception e) {
            fail("Exception occurred during test: " + e.getMessage());
        }
    }
}