package com.tco.Requests

public class DistancesRequest {
    private Places places;
    final Double earthRadius;
    final String formula;

    public DistancesRequest(Places places, Double earthRadius, String formula){
        this.places = places;
        this.earthRadius = earthRadius;
        this.formula = formula;
    }

    public void buildResponse(){
        
    }
}
