package com.tco.requests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import com.tco.misc.BadRequestException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class TestFindRequest {
    private FindRequest findRequest;
    private String match;
    private List<String> type;
    private List<String> where;
    private Integer limit;
    private Places places;

    @BeforeEach 
    public void setup(){
        match = "Denver";
        type = new ArrayList<>();
        type.add("city");
        where = new ArrayList<>();
        where.add("United States");
        limit = 5;
        places = new Places();
        findRequest = new FindRequest(match, type, where, limit, 0, places);
    }

    @Test
    @DisplayName("gilberte testing FindRequest Class existence")
    public void testFindRequestClassExists() {
        try {
            Class.forName("com.tco.requests.FindRequest");
        } catch(ClassNotFoundException e) {
            fail("the class com.tco.requests.FindRequest doesn't exist");
        }
    }

    @Test
    @DisplayName("edwardd Test FindRequest requestType is set")
    public void testRequestTypeIsSet() {
        assertEquals("find", findRequest.getRequestType(), 
            "The requestType should be 'find'");
    }

    @Test
    @DisplayName("edwardd Test FindRequest default constructor")
    public void testDefaultConstructor() {
        FindRequest request = new FindRequest();
        assertEquals("find", request.getRequestType(), 
            "Default constructor should set requestType to 'find'");
    }

    @Test
    @DisplayName("edwardd Test BuildResponse with null match")
    public void testBuildResponseWithNullMatch() {

        FindRequest request = new FindRequest(null, type, where, 5, null, new Places(), 6371.0, "vincenty");

        assertDoesNotThrow(() -> {
            try {
                request.buildResponse();
            } catch (BadRequestException e) {

            }
        }, "BuildResponse should either complete successfully or throw only BadRequestException for null match");
    }
    
    @Test
    @DisplayName("edwardd Test BuildResponse initializes places if null")
    public void testBuildResponseInitializesPlaces() {
        // Create request with null places
        FindRequest request = new FindRequest("Denver", type, where, 5, null, null, 6371.0, "vincenty");
        
        try {

            try {
                request.buildResponse();
            } catch (BadRequestException e) {

            }

            Field placesField = FindRequest.class.getDeclaredField("places");
            placesField.setAccessible(true);
            Places placesValue = (Places) placesField.get(request);
            
            assertNotNull(placesValue, "Places should be initialized if it was null");
        } catch (Exception e) {
            fail("Unexpected exception: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("edwardd Test BuildResponse sets default limit if null")
    public void testBuildResponseSetsDefaultLimit() {
        FindRequest request = new FindRequest("Denver", type, where, null, null, new Places(), 6371.0, "vincenty");
        
        try {
            try {
                request.buildResponse();
            } catch (BadRequestException e) {
            }

            Field limitField = FindRequest.class.getDeclaredField("limit");
            limitField.setAccessible(true);
            Integer limitValue = (Integer) limitField.get(request);
            
            assertEquals(50, limitValue, "Limit should be set to default value (50) if it was null");
        } catch (Exception e) {
            fail("Unexpected exception: " + e.getMessage());
        }
    }
}