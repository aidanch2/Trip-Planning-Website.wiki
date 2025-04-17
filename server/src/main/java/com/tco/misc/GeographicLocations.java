package com.tco.misc;
import com.tco.requests.Places;
import com.tco.requests.Place;
import com.tco.requests.Distances;
import com.tco.requests.FindRequest;
import com.tco.requests.NearRequest;
import java.lang.Exception;
import java.lang.String;


public class GeographicLocations {
    protected final double earthRadius;
    protected final String formula;

    public GeographicLocations(double earthRadius, String formula){
        this.earthRadius = earthRadius;
        this.formula = formula;
    }
    
    public Places find(String match, String type, String where, Integer limit) throws BadRequestException{
        try{
            String sql = Select.matchExtended(match, type, where, limit);
            return Database.places(sql, limit);
        } catch (Exception e){
            throw new BadRequestException();
        }
    }

    // added the throws BadRequestExpetion so the try block can be closed
    public int found(String match, String type, String where) throws BadRequestException{
        if(match == null){
            throw new BadRequestException();
        }
        try {
            String sql = Select.foundExtended(match, type, where);
            return Database.found(sql);
        }
        catch (Exception e) {

        e.printStackTrace();
            throw new BadRequestException();
        }
    }

    public Places near(Place place, Double distance, Double earthRadius, String formula, Integer limit) throws BadRequestException {
        if (distance == null || distance < 0) {
            throw new BadRequestException();
        }
        double lat = place.latRadians();
        double lon = place.lonRadians();

        double degreesPerUnit = 180.0 / (Math.PI * earthRadius);
        double latMin = lat - (distance * degreesPerUnit);
        double latMax = lat + (distance * degreesPerUnit);
        double lonMin = lon - (distance * degreesPerUnit / Math.cos(lat));
        double lonMax = lon + (distance * degreesPerUnit / Math.cos(lat));

        String sql = Select.near(latMin, latMax, lonMin, lonMax, limit);
        Places nearbyPlaces;
        try {
            nearbyPlaces = Database.places(sql, limit);
        } catch (Exception e) {
            throw new BadRequestException();
        }

        CalculatorFactory calcFactory = new CalculatorFactory();
        DistanceCalculator calc = calcFactory.get(formula);

        Places filtered = new Places();

        for(Place p : nearbyPlaces){
            long calcDistances = calc.between(place, p, earthRadius);
            if(calcDistances <= distance) {
                filtered.add(p);
                if(filtered.size() == limit){
                    break;
                }
            }
        }

        return filtered;
    }

    public Distances distances(Place place, Places places) throws BadRequestException{
        Distances distances = new Distances();
        CalculatorFactory calculatorFactory = new CalculatorFactory();
       
        DistanceCalculator calculator = calculatorFactory.get(formula);

        for(Place p : places){
            long distance = calculator.between(place, p, earthRadius);
            distances.add(distance);
        }

        return distances;
    }
}
