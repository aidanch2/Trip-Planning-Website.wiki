package com.tco.misc;
import java.lang.Math;
// Error was recieved while trying to implement DistanceCalculator,
//it has override the between method in order to implement it

// Help from Tyler Mccuistion of t42 with the Vincenty Calculator as we hit a roadblock on it

public class VincentyCalculator implements DistanceCalculator {
    public VincentyCalculator(){}


    
    @Override
    public long between(GeographicCoordinate from, GeographicCoordinate to, double earthRadius){

        Double lamb1 = from.lonRadians();
        Double theta1 = from.latRadians();
        Double lamb2 = to.lonRadians();
        Double theta2 = to.latRadians();
        Double lambDiff = Math.abs(lamb1-lamb2);
        
        Double numerator = Math.sqrt(   Math.pow((Math.cos(theta2) * Math.sin(lambDiff)), 2) + Math.pow(Math.cos(theta1) * Math.sin(theta2) - Math.sin(theta1) * Math.cos(theta2) * Math.cos(lambDiff), 2));
        Double denominator = Math.sin(theta1) * Math.sin(theta2) + Math.cos(theta1) *  Math.cos(theta2) * Math.cos(lambDiff);

        Double deltaSigma = Math.atan2(numerator, denominator);

        return Math.round(earthRadius * deltaSigma);
}

}
