package com.tco.misc;

// Error was recieved while trying to implement DistanceCalculator,
//it has override the between method in order to implement it

public class VincentyCalculator implements DistanceCalculator {
    

    public VincentyCalculator(){}
    @Override
    public long between(GeographicCoordinate from, GeographicCoordinate to, double earthRadius){
        //return 0L;
        throw new UnsupportedOperationException("Method not yet implemented");
}

}
