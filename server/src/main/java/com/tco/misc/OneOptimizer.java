package com.tco.misc;
import com.tco.requests.Places;
public class OneOptimizer extends TourOptimizer {
    //this class does default operations (nearest neighbor alg) from TourOptimizer
    public OneOptimizer(Places places, double earthRadius, String formula, double response){
        super(places, earthRadius, formula, response);
    }
    public Places construct(){
        throw new UnsupportedOperationException("nearest neighbor needs to be implemented here");
    }

}