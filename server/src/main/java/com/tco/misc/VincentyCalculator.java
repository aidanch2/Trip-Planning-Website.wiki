package com.tco.misc;
import java.lang.Math;
// Error was recieved while trying to implement DistanceCalculator,
//it has override the between method in order to implement it

// Help from Tyler Mccuistion of t42 with the Vincenty Calculator as we hit a roadblock on it

public class VincentyCalculator implements DistanceCalculator {
    public VincentyCalculator(){}


    
    @Override
    public long between(GeographicCoordinate from, GeographicCoordinate to, double earthRadius){
        double lon1 = from.lonRadians();
        double lat1 = from.latRadians();
        double lon2 = to.lonRadians();
        double lat2 = to.latRadians();
        boolean loopVar = false;
        int iterationMax = 0;
        double a = earthRadius;
        //earth flattening value, should be universal regardless of earth radius
        double f = 1/298.257223563;
        double b = a * (1-f);
        //initial bearings
        double U1 = Math.atan((1-f)* Math.tan(lat1));
        double U2 = Math.atan((1-f)* Math.tan(lat2));

        double lonDifference = lon2 - lon1;
        double approx = lonDifference;

        //variables ill need after iteration
        while(loopVar == false){
        double sigmaSine = Math.sqrt(  Math.pow(Math.cos(U2) * Math.sin(approx), 2) + Math.pow(Math.cos(U1) * Math.sin(U2) - Math.sin(U1) * Math.cos(U2) * Math.cos(approx), 2) );
        double sigmaCosine = Math.sin(U1) * Math.sin(U2) + Math.cos(U1) * Math.cos(U2) * Math.cos(approx);
        double sigma = Math.atan2(sigmaSine, sigmaCosine);
        double sineAlpha = (Math.cos(U1) * Math.cos(U2) * Math.sin(approx)) / Math.sin(sigma);
        double cosineSquaredAlpha = 1 - Math.pow(sineAlpha, 2);
        double cosine2SigmaM = Math.cos(sigma) - (2 * Math.sin(U1) * Math.sin(U2))/cosineSquaredAlpha;
        double C = (f/16) * cosineSquaredAlpha * (4 + f * (4 - 3 * cosineSquaredAlpha));
        double newApprox = lonDifference + (1-C) * f * sineAlpha * (sigma + C * sigmaSine * (cosine2SigmaM + C * sigmaCosine *(-1 + 2 * Math.pow(cosine2SigmaM, 2))));
        if(Math.abs(approx - newApprox) <= Math.pow(10, -12)){
            approx = newApprox;
            loopVar = true;
            double uSquared = cosineSquaredAlpha * ((Math.pow(a, 2) - Math.pow(b, 2) ) / Math.pow(b, 2));
            double A = 1 + (uSquared/16384) * (4096 + uSquared * (-768 + uSquared * (320 - 175 * uSquared)));
            double B = (uSquared/1024) * (256 + uSquared * (-128 + uSquared * (74 - 47 * uSquared)));
            double deltaSig = B * sigmaSine * (cosine2SigmaM + (1/4) * B * (sigmaCosine * (-1 + 2 * Math.pow(cosine2SigmaM, 2)) - (1/6) * B * cosine2SigmaM * (-3 + 4 * Math.pow(sigmaSine, 2)) * (-3 + 4 * Math.pow(sigmaCosine, 2)) ));
            double s = b * A * (sigma - deltaSig);
            double a1 = Math.atan((Math.cos(U2) * Math.sin(approx))/(Math.cos(U1) * Math.sin(U2) - Math.sin(U1) * Math.cos(U2) * Math.cos(approx)));
            double a2 = Math.atan((Math.cos(U1) * Math.sin(approx))/ (-1 * Math.sin(U1) * Math.cos(U2) + Math.cos(U1) * Math.sin(U2) * Math.cos(approx)));
            return Math.round(s);
        } else{
            if(iterationMax >= 100){
                return -1;
            }
            approx = newApprox;
            iterationMax++;
        }
        }
        return -1;
}

}
