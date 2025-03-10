package com.tco.requests;
public class TourRequest extends Request {
    Places places;
    Double earthRadius;
    String formula;
    Double response;
    public TourRequest(Places places, Double earthRadius, String formula, Double response){
        this.places = places;
        this.earthRadius = earthRadius;
        this.formula = formula;
        this.response = response;
    }

    @Override 
    public void buildResponse(){
        throw new UnsupportedOperationException("method is not implemented yet");
    }
}


