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

    public Double getearthRadius(){
        return earthRadius;
    }

    public String getformula(){
        return formula;
    }

    public Distances getdistances(){
        return distances;
    }

    public Places getPlaces(){
        return places;
    }
}
