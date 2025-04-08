package com.tco.misc;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

public class TestCredential {

    @Test
    @DisplayName("gilberte testing Credential class exists")
    public void TestCredentialExists() {
        try{
        Class.forName("com.tco.misc.Credential");
        } catch(ClassNotFoundException e){
            fail("the class com.tco.misc.Credential doesent exist");
        }
    }
    
}
