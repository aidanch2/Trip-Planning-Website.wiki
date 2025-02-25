package com.tco.misc;

public class HaversineCalculator implements DistanceCalculator {

    public HaversineCalculator() {} 
    private double calcInnerSum(double deltaLat, double deltaLon, double lat1, double lat2){
        double sum = Math.sin(deltaLat/2) * Math.sin(deltaLat/2) +
        Math.cos(lat1) * Math.cos(lat2) *
        Math.sin(deltaLon/2) * Math.sin(deltaLon/2);
        return sum;
    }
    @Override
    public long between(GeographicCoordinate from, GeographicCoordinate to, double earthRadius) {
        double lat1 = from.latRadians();
        double lon1 = from.lonRadians();
        double lat2 = to.latRadians();
        double lon2 = to.lonRadians();
        
        double deltaLat = lat2 - lat1;
        double deltaLon = lon2 - lon1;
        
        double a = calcInnerSum(deltaLat, deltaLon, lat1, lat2);
        
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        
        Double distance = earthRadius * c;
        
        return Math.round(distance);
    }
}
