package com.tco.misc;

public class Select {
    private final static String TABLE = "cities";
    private final static String COLUMN = "city";
    private final static String COLUMNS = "city,city_ascii,city_alt,lat,lng,country,admin_name,admin_name_ascii,admin_type,capital,population,population_proper";

    public  static String near(double latMin, double latMax, double lonMin, double lonMax, int limit) {
        String where = String.format(" WHERE lat BETWEEN %f AND %f AND lng BETWEEN %f AND %f ", latMin, latMax, lonMin, lonMax);
        return statement(where, COLUMNS + " ", "LIMIT " + limit);
    }

    public static String found(String match) {
        String where = " WHERE " + COLUMN + " LIKE \"%" + match + "%\" ";
        return statement(where, "COUNT(*) AS count ", "");
    }

    public static String foundExtended(String match, String type, String where) {
        StringBuilder whereEquals = new StringBuilder(" WHERE 1=1");

        if (match != null && !match.isEmpty()) {
            whereEquals.append(" AND (city LIKE \"%" + match + "%\" OR city_ascii LIKE \"%" + match + "%\" OR admin_name LIKE \"%" + match + "%\" OR country LIKE \"%" + match + "%\")");
        }
        if (type != null && !type.isEmpty()) {
            whereEquals.append(" AND admin_type = \"" + type + "\"");
        }
        if (where != null && !where.isEmpty()) {
            whereEquals.append(" AND country = \"" + where + "\"");
        }
        return statement(whereEquals.toString(), "COUNT(*) AS count","");
    }

    public static String match(String match, int limit) {
        String where = " WHERE " + COLUMN + " LIKE \"%" + match + "%\" ";
        return statement(where, COLUMNS + " ", "LIMIT " + limit);
    }

    public static String matchExtended(String match, String type, String where, int limit){
        StringBuilder whereEquals = new StringBuilder(" WHERE 1=1");

        if (match != null && !match.isEmpty()) {
            whereEquals.append(" AND (city LIKE \"%" + match + "%\" OR city_ascii LIKE \"%" + match + "%\" OR admin_name LIKE \"%" + match + "%\" OR country LIKE \"%" + match + "%\")");
        }
        if (type != null && !type.isEmpty()) {
            whereEquals.append(" AND admin_type = \"" + type + "\"");
        }
        if (where != null && !where.isEmpty()) {
            whereEquals.append(" AND country = \"" + where + "\"");
        }

        return statement(whereEquals.toString(), COLUMNS + " ", "LIMIT " + limit);
    }

    static String statement(String where, String data, String limit) {
        return "SELECT "
              + data
              + " FROM " + TABLE
              + where
              + limit
              + " ;";
    }
}
