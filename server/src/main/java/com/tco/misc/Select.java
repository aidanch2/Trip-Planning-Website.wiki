package com.tco.misc;

public class Select {
    private final static String TABLE = "cities";
    private final static String COLUMN = "city";
    private final static String COLUMNS = "city,city_ascii,city_alt,lat,lng,country,admin_name,admin_name_ascii,admin_type,capital,population,population_proper";


    public  static String near(int limit) {
        String where =  " WHERE lat BETWEEN 39.5 AND 40.5 AND lng BETWEEN -105.5 AND -104.5 ";
        return statement(where, COLUMNS + " ", "LIMIT " + limit);
    }
    public static String found(String match) {
        String where = " WHERE " + COLUMN + " LIKE \"%" + match + "%\" ";
        return statement(where, "COUNT(*) AS count ", "");
    }

    public static String match(String match, int limit) {
        String where = " WHERE " + COLUMN + " LIKE \"%" + match + "%\" ";
        return statement(where, COLUMNS + " ", "LIMIT " + limit);
    }

    private static String statement(String where, String data, String limit) {
        return "SELECT "
              + data
              + " FROM " + TABLE
              + where
              + limit
              + " ;";
    }
}
