package com.tco.requests;

import com.tco.misc.DistanceCalculator;
import com.tco.misc.HaversineCalculator;
import com.tco.misc.VincentyCalculator;
import com.tco.misc.CosinesCalculator;
import com.tco.misc.BadRequestException;

// Refactored our implementation of distances by chatting with t27. 

public class DistancesRequest extends Request {
    private Double earthRadius;
    private String formula;
    private Distances distances;
    private Places places;
        
    public DistancesRequest(Double earthRadius, String formula, Places places, String requestType) {
        this.earthRadius = earthRadius;
        this.formula = formula;
        this.places = places;
        this.requestType = requestType;
    }

    @Override
    public void buildResponse() throws BadRequestException {
        distances = new Distances();

        if (places.isEmpty()) {
            distances = new Distances();
        } else if(places.size() == 1) {
            distances.add(0L);
        } else if (places.size() >= 2) {
            DistanceCalculator calculator = selectCalculator(formula);
            calculateDistancesBetweenPlaces(calculator);
            addReturnDistance(calculator);
        }
    }
    
    public DistanceCalculator selectCalculator(String formula) throws BadRequestException {
        DistanceCalculator calculator;

        String selectedFormula = (formula == null) ? "vincenty" : formula.toLowerCase();

        if (selectedFormula.equals("haversine")) {
            calculator = new HaversineCalculator();
        } else if(selectedFormula.equals("vincenty")) {
            calculator = new VincentyCalculator(); 
        }  else if (selectedFormula.equals("cosines")) {
            calculator = new CosinesCalculator();
        } else {
            throw new BadRequestException();
        }
        return calculator;
    }

    private long calculateDistance(Place from, Place to, DistanceCalculator calculator) {
        return calculator.between(from, to, earthRadius);
    }

    private void calculateDistancesBetweenPlaces(DistanceCalculator calculator) {
        for (int i = 0; i < places.size() - 1; i++) {
            distances.add(calculateDistance(places.get(i), places.get(i + 1), calculator));
        }
    }
    
    private void addReturnDistance(DistanceCalculator calculator) {
        distances.add(calculateDistance(
            places.get(places.size() - 1), 
            places.get(0), 
            calculator
        ));
    }

}