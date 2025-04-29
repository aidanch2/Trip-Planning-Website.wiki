package com.tco.misc;
import com.tco.requests.Places;
import com.tco.requests.Place;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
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
    @Test
    @DisplayName("gilberte testing count returns 1")

    public void testCountOneResult() throws Exception {
        ResultSet results = Mockito.mock(ResultSet.class);

        Mockito.when(results.next()).thenReturn(true);
        Mockito.when(results.getInt("count")).thenReturn(1);

    
        Integer count = Database.count(results);
        assertEquals(1, count, "Count should be 1");

    }

    @Test
    @DisplayName("gilberte testing count with empty")
    public void testCountEmpty() throws Exception {
        ResultSet results = Mockito.mock(ResultSet.class);

        Mockito.when(results.next()).thenReturn(false);

        Exception e = assertThrows(Exception.class, () -> Database.count(results));
        assertEquals("No count results in found query.", e.getMessage());

    }

    @Test
    @DisplayName("gilberte test convertQueryToPlaces() ")
    public void testConvertQueryToPlaces() throws Exception {
        ResultSet results = Mockito.mock(ResultSet.class);

        Mockito.when(results.next()).thenReturn(true).thenReturn(false);
        Mockito.when(results.getString("city")).thenReturn("Dublin");
        Mockito.when(results.getString("country")).thenReturn("Ireland");
        Mockito.when(results.getString("lat")).thenReturn("53.35");
        Mockito.when(results.getString("lng")).thenReturn("-6.2603");

        String columns = "city,city_ascii,city_alt,lat,lng,country,admin_name,admin_name_ascii,admin_type,capital,population,population_proper";
        Places places = Database.convertQueryResultsToPlaces(results, columns);

        assertEquals(1, places.size(), "Should return one place");
        Place place = places.get(0);
        assertEquals("Dublin", place.get("city"));
        assertEquals("Ireland", place.get("country"));
        assertEquals("53.35", place.get("lat"));
        assertEquals("-6.2603", place.get("lng"));
        assertEquals("1", place.get("index"));
    }
}