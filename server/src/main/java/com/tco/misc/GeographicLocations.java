package com.tco.misc;
import com.tco.requests.Places;
import com.tco.requests.Place;
import com.tco.requests.Distances;
import com.tco.requests.FindRequest;
// import com.tco.requests.NearRequest;

public class GeographicLocations {
    protected final double earthRadius;
    protected final String formula;

    public GeographicLocations(double earthRadius, String formula){
        this.earthRadius = earthRadius;
        this.formula = formula;
    }
    
    public Places find(String match, String type, String where, Integer limit) {
        return new Places();
    }

    // public int found(String match, String type, String where) {
    //     return 0;
    // }

    public Places near(Place place, Double distance, Double earthRadius, String formula, Integer limit) {
        return new Places();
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
