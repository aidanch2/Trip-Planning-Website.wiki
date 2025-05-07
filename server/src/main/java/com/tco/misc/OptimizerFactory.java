package com.tco.misc;
import com.tco.requests.Places;

public class OptimizerFactory {

    public static int oneOptTime(int n){
        if(n <= 7){return 30;}
        if(n <= 52){return 35;}
        if(n <= 102){return 45;}
        if(n <= 152){return 50;}
        if(n <= 202){return 120;}
        if(n <= 252){return 120;}
        if(n <= 302){return 130;}
        if(n <= 402){return 200;}
        if(n <= 502){return 300;}
        if(n <= 800){return 1000;}
        return 200;
    }

    public static int twoOptTime(int n){
        if(n <= 7){return 35;}
        if(n <= 52){return 35;}
        if(n <= 102){return 50;}
        if(n <= 152){return 60;}
        if(n <= 202){return 70;}
        if(n <= 252){return 150;}
        if(n <= 302){return 250;}
        if(n <= 402){return 350;}
        if(n <= 502){return 550;}
        if(n <= 600){return 1000;}
        return 2000;
    }

    public static int threeOptTime(int n){
        if(n <= 10){return 40;}
        if(n <= 15){return 40;}
        if(n <= 20){return 60;}
        if(n <= 25){return 200;}
        if(n <= 30){return 250;}
        if(n <= 35){return 300;}
        if(n <= 40){return 1000;}
        return 2000;
    }


    public static TourOptimizer get(Places places, Double earthRadius, String formula, Double response) {
        TourOptimizer optimizer = new NoOptimizer(places, earthRadius, formula, 0.0);; 
        int n = places.size();
        double one = oneOptTime(n)/1000;
        double two = twoOptTime(n)/1000;
        double three = threeOptTime(n)/1000;
        


        if (response == null || response <= 0) {
            return optimizer;
        } else if(three <= response){
            optimizer = new ThreeOptimizer(places, earthRadius, formula, response);
        } else if(two <= response){
            optimizer = new TwoOptimizer(places, earthRadius, formula, response);
        } else if(one <= response){
            optimizer = new OneOptimizer(places, earthRadius, formula, response);
        } else {
        }

        
        // add other optimizers as they get added
        return optimizer;
    }
}