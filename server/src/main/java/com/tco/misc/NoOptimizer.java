package com.tco.misc;
import com.tco.requests.Places;

public class NoOptimizer extends TourOptimizer {
    public NoOptimizer(Places places, double earthRadius, String formula, double response){
        super(places, earthRadius, formula, response);
    }
    @Override
        public Places construct(){
        return this.places;
    }
}
