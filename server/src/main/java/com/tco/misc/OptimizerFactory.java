package com.tco.misc;
import com.tco.requests.Places;

public class OptimizerFactory {

    public static TourOptimizer get(Places places, Double earthRadius, String formula, Double response) {
        TourOptimizer optimizer; 

        if (response == null || response <= 0) {
            optimizer = new NoOptimizer(places, earthRadius, formula, 0.0);
        } else {
            optimizer = new OneOptimizer(places, earthRadius, formula, response);
        }
        // add other optimizers as they get added
        return optimizer;
    }
}