package com.tco.misc;
import com.tco.requests.Places;

public abstract class TourOptimizer {
   protected Places places;
   protected double earthRadius;
   protected String formula;
   protected double response;
    public TourOptimizer(Places places, Double earthRadius, String formula, Double response){
        this.places = places;
        this.earthRadius = earthRadius;
        this.formula = formula;
        this.response = response;
    }
    public Places construct(){
        //needs nearest neighbor implimentation
        throw new UnsupportedOperationException("method is not implemented yet");
    }
    public void improve(){
    }
}
