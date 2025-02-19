package com.tco.requests;

public class DistancesRequest {
    //Places needs to be implemented
    final Double earthRadius;
    final String formula;

    public DistancesRequest(Double earthRadius, String formula){
        this.earthRadius = earthRadius;
        this.formula = formula;
    }

    public void buildResponse(){
        /*
         * Requires implementation of calculators, Distances, Places class.
         * 
         */

         throw new UnsupportedOperationException();
    }
}
