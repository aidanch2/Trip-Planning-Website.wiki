package com.tco.requests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
public class TestDatabase {


    @Test
    @DisplayName("aidanch2 testing Database Class existence")
    public void databaseClassExists() {
        try{
        Class.forName("com.tco.misc.Database");
        } catch(ClassNotFoundException e){
            fail("the class com.tco.misc.Database doesent exist");
        }
    }
 
    
}