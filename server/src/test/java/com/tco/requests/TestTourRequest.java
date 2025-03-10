

package com.tco.requests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
public class TestTourRequest {
    
    @Test
    @DisplayName("aidanch2 testing TourRequest Class existence")
    public void tourRequestClassExists() {
        try{
        Class.forName("com.tco.requests.TourRequest");
        } catch(ClassNotFoundException e){
            fail("the class com.tco.requests.TourRequest doesent exist");
        }
    }

}
