package com.tco.misc;

import com.tco.misc.BadRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class TestSelect {
    
    @Test
    @DisplayName("gilberte testing Select Class existence")
    public void testSelectClassExists() {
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
    @Test
    @DisplayName("gilberte testing near method")
    public void testNearMethod() {
        String sql = Select.near(30.0, 40.0, -120.0, -115.0, 5);
        String expected = "SELECT city,city_ascii,city_alt,lat,lng,country,admin_name,admin_name_ascii,admin_type,capital,population,population_proper  FROM cities WHERE lat BETWEEN 30.000000 AND 40.000000 AND lng BETWEEN -120.000000 AND -115.000000 LIMIT 5 ;";
        assertEquals(expected, sql);
        
    }
    @Test
    @DisplayName("gilberte testing match method")
    public void testMatchMethod() {
        String sql = Select.match("Switzerland", 4);
        String expected = "SELECT city,city_ascii,city_alt,lat,lng,country,admin_name,admin_name_ascii,admin_type,capital,population,population_proper  FROM cities WHERE city LIKE \"%Switzerland%\" LIMIT 4 ;";
        assertEquals(expected, sql);
        
    }

    @Test
    @DisplayName("gilberte testing foundExtended method with match, type, and where") 
    public void testFoundExtendedMethodAll() {
        String actual = Select.foundExtended("Boulder", "state", "United States");
        String expected = "SELECT COUNT(*) AS count FROM cities WHERE 1=1 AND (city LIKE \"%Boulder%\" OR city_ascii LIKE \"%Boulder%\" OR admin_name LIKE \"%Boulder%\" OR country LIKE \"%Boulder%\") AND admin_type = \"state\" AND country = \"United States\" ;";
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("gilberte testing matchExtended method with null values") 
    public void testMatchExtendedNull() {
        String actual = Select.matchExtended(null, null, null, 1);
        String expected = "SELECT city,city_ascii,city_alt,lat,lng,country,admin_name,admin_name_ascii,admin_type,capital,population,population_proper  FROM cities WHERE 1=1LIMIT 1 ;";
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("gilberte testing matchExtended method with match, type, where, and limit") 
    public void testMatchExtendedAll() {
        String actual = Select.matchExtended("New", "other", "United States", 5);
        String expected = "SELECT city,city_ascii,city_alt,lat,lng,country,admin_name,admin_name_ascii,admin_type,capital,population,population_proper " +
                      " FROM cities WHERE 1=1" +
                      " AND (city LIKE \"%New%\" OR city_ascii LIKE \"%New%\" OR admin_name LIKE \"%New%\" OR country LIKE \"%New%\")" +
                      " AND admin_type = \"other\"" +
                      " AND country = \"United States\"" +
                      "LIMIT 5 ;";
        assertEquals(expected, actual);
    }
}
