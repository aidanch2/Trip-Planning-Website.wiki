package com.tco.requests;
import java.util.List;


public class NearRequest extends Request{
    private Place place;
    private Integer distance;
    private Double earthRadius;
    private String formula;
    private Integer limit;
    private Places places;
    private Distances distances;


    public NearRequest(Place place, Integer distance, Double earthRadius, String formula, Integer limit, Places places, Distances distances){
        this.place = place;
        this.distance = distance;
        this.earthRadius = earthRadius;
        this.formula = formula;
        this.limit = limit;
        this.places = places;
        this.distances = distances;
    }
    

    public void buildResponse(){
        throw new UnsupportedOperationException("this method is not yet implimented");
    }


}
