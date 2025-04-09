package com.tco.requests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
public class TestNearRequest {


    @Test
    @DisplayName("aidanch2 testing NearRequest Class existence")
    public void nearRequestClassExists() {
        try{
        Class.forName("com.tco.requests.NearRequest");
        } catch(ClassNotFoundException e){
            fail("the class com.tco.requests.NearRequest doesent exist");
        }
    }

    
}