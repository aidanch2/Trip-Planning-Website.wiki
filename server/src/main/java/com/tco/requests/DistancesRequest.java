package com.tco.requests;

public class DistancesRequest {
    //Places needs to be implemented
    private Double earthRadius;
    private String formula;
    private Distances distances;
    private Places places;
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

    public getearthRadius(){
        return earthRadius;
    }

    public getformula(){
        return formula;
    }

    public getdistances(){
        return distances;
    }

    public getPlaces(){
        return places;
    }
}
