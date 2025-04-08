package com.tco.requests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import com.tco.misc.BadRequestException;
import org.junit.jupiter.api.BeforeEach;
import java.lang.reflect.Field;

public class TestFindRequest {


    @Test
    @DisplayName("gilberte testing FindRequest Class existence")
    public void tourRequestClassExists() {
        try{
        Class.forName("com.tco.requests.FindRequest");
        } catch(ClassNotFoundException e){
            fail("the class com.tco.requests.FindRequest doesent exist");
        }
    }
}