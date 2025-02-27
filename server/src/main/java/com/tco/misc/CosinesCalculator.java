package com.tco.misc;

public class CosinesCalculator implements DistanceCalculator { 

    @Override
    public long between(GeographicCoordinate from, GeographicCoordinate to, double earthRadius) {
        
        double deltaLambda = to.lonRadians() - from.lonRadians();
        double phi1= from.latRadians(); 
        double phi2 = to.latRadians();

        double deltaSigma = Math.acos((Math.sin(phi1)*Math.sin(phi2)) 
                                    + (Math.cos(phi1)*Math.cos(phi2)* Math.cos(deltaLambda)));
        
        return Math.round(deltaSigma*earthRadius);
        
    }
}
