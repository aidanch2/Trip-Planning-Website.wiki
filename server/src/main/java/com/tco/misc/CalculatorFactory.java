package com.tco.misc;
import java.util.ArrayList;
import java.util.List;


import com.tco.misc.BadRequestException;

public class CalculatorFactory {
    public DistanceCalculator get(String formula) throws BadRequestException{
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

    public List<String> supported() {
        List<String> supportedCalculators = new ArrayList<>();
        supportedCalculators.add("vincenty");
        supportedCalculators.add("haversine");
        supportedCalculators.add("cosines");
        return supportedCalculators;
    }
    
}
