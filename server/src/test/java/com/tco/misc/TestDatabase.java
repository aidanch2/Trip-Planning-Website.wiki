package com.tco.misc;
import com.tco.requests.Places;
import com.tco.requests.Place;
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

    @Test
    @DisplayName("gilberte testing Found New York")
    public void testFoundNewYork() throws Exception {
        String sql = "SELECT COUNT(*) AS count FROM cities WHERE city = 'New York' AND country = 'United States'";

        Integer count = Database.found(sql);

        assertTrue(count >= 1, "At least one city named'New York' in the United States should be found");
    }

    @Test
    @DisplayName("gilberte testing Found with a city that does not exist")
    public void testFoundCityDNE() throws Exception {

        String sql = "SELECT COUNT(*) AS count FROM cities WHERE city = 'XYZ'";

        Integer count = Database.found(sql);
        assertEquals(0, count, "The count should be 0.");
    }

    @Test
    @DisplayName("gilberte testing Places with Dublin, Ireland")
    public void testPlacesDublin() throws Exception {

        String sql = "SELECT * FROM cities WHERE city = 'Dublin' AND country = 'Ireland' LIMIT 1";
        Integer limit = 1;

        Places places = Database.places(sql, limit);

        assertEquals(1, places.size(), "There should be one result for Dublin, Ireland");
        
    }
    @Test
    @DisplayName("gilberte testing Places query")
    public void testPlacesQuery() throws Exception {
        String sql = "SELECT * FROM cities WHERE city = 'Dublin' AND country = 'Ireland' LIMIT 1";
        Integer limit = 1;

        Places places = Database.places(sql, limit);

        Place place = places.get(0);
        assertEquals("Dublin", place.get("city"));
        assertEquals("Ireland", place.get("country"));
        assertEquals("53.35", place.get("lat")); 
        assertEquals("-6.2603", place.get("lng")); 
    }

    @Test
    @DisplayName("gilberte testing Places empty")
    public void testPlacesempty() throws Exception {

        String sql = "SELECT * FROM cities WHERE city = ' 'LIMIT 1";
        Integer limit = 1;

        Places places = Database.places(sql, limit);

        assertTrue(places.isEmpty(), "places should be empty.");
        
    }

}