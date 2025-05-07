package com.tco.requests;
import java.util.List;
import com.tco.misc.GeographicLocations;
import com.tco.misc.CalculatorFactory;
import com.tco.misc.DistanceCalculator;
import com.tco.misc.BadRequestException;
import com.tco.requests.Places;
import com.tco.requests.Place;
import com.tco.requests.Distances;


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

    public void buildResponse() throws BadRequestException {
        if (place == null || distance == null || earthRadius == null || formula == null || limit == null) {
            throw new IllegalArgumentException("Required parameters missing for near request");
        } 
        
        GeographicLocations local = new GeographicLocations(earthRadius, formula);
        this.places = local.near(place, distance.doubleValue(), earthRadius, formula, limit);

        if (places != null && !places.isEmpty()) {
            this.distances = local.distances(place, places);
        } else {
            this.distances = new Distances();
        }
    }

}
