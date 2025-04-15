package com.tco.misc;

import com.tco.misc.BadRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class TestSelect {
    
    @Test
    @DisplayName("gilberte testing Select Class existence")
    public void SelectClassExists() {
        try{
        Class.forName("com.tco.misc.Select");
        } catch(ClassNotFoundException e){
            fail("the class com.tco.misc.Select doesent exist");
        }
    }

    @Test
    @DisplayName("adelle testing foundExtended method with empty values") 
    public void testFoundExtendedMethod() {
        String actual = Select.foundExtended(null, null, null);
        String expected = "SELECT COUNT(*) AS count FROM cities WHERE 1=1 ;";
        assertEquals(expected, actual);
    }
}
