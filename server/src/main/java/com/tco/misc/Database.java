package com.tco.misc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.lang.Exception;
import com.tco.requests.Places;
import com.tco.requests.Place;

 class Database {


     final static String COLUMNS = "city,city_ascii,city_alt,lat,lng,country,admin_name,admin_name_ascii,admin_type,capital,population,population_proper";

    
    static Integer found(String sql) throws Exception {

        try (
              // connect to the database and query
              Connection conn = DriverManager.getConnection(Credential.URL, Credential.USER,
                    Credential.PASSWORD);
              Statement query = conn.createStatement();
              ResultSet results = query.executeQuery(sql)
        ) {
            return count(results);
        } catch (Exception e) {
            throw e;
        }
    }

    private static Integer count(ResultSet results) throws Exception {
        if (results.next()) {
            return results.getInt("count");
        }
        throw new Exception("No count results in found query.");
    }


    static Places places(String sql, Integer limit) throws Exception {
        String url = Credential.URL;
        String user = Credential.USER;
        String password = Credential.PASSWORD;
        try (
              // connect to the database and query
              Connection conn = DriverManager.getConnection(url, user, password);
              Statement query = conn.createStatement();
              ResultSet results = query.executeQuery(sql)
        ) {

            return convertQueryResultsToPlaces(results, COLUMNS);
        } catch (Exception e) {
            throw e;
        }
    }


    private static Places convertQueryResultsToPlaces(ResultSet results, String columns)
          throws Exception {
        int count = 0;
        String[] cols = columns.split(",");
        Places places = new Places();
        while (results.next()) {
            Place place = new Place();
            for (String col : cols) {
                place.put(col, results.getString(col));
            }
            place.put("name", place.get("city")); 
            place.put("latitude", place.get("lat"));
            place.put("longitude", place.get("lng"));
            place.put("municipality", place.get("city")); 
            place.put("region", place.get("admin_name")); 
            place.put("country", place.get("country")); 
            place.put("population", place.get("population_proper")); 
            place.put("timezone", place.get("timezone")); 
            place.put("regionType", place.get("admin_type")); 
            place.put("index", String.format("%d", ++count));
            places.add(place);
        }
        return places;
    }

 
}