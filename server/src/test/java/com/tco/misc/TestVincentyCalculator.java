
package com.tco.misc;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import com.tco.requests.Place;
import static org.junit.jupiter.api.Assertions.*;

public class TestVincentyCalculator{

    @Test
    @DisplayName("aidanch2 testing VincentyCalculator Class existence")
    public void VincentyCalcClassExists() {
        try{
        Class.forName("com.tco.misc.VincentyCalculator");
        } catch(ClassNotFoundException e){
            fail("the class com.tco.misc.VincentyCalculator doesent exist");
        }
    }


    @Test
    @DisplayName("aidanch2: testing VCalc distance")
     public void VincentyCalcWorkingDistance(){
        //numbers sampled from netID adbarnes.json in distances tests of student repo 
        double earthRadius = 6378244;    
        Place geo1 = new Place("8.54431", "-0.38561");
        Place geo2 = new Place("7.40283", "0.94241");
        VincentyCalculator vCalc = new VincentyCalculator();
        long distance = vCalc.between(geo1, geo2, earthRadius);
        assertEquals(193860, distance);
        Place geo3 = new Place("-2.40432", "6.52427");
        Place geo4 = new Place( "-6.93043", "-13.34253");
        long distance2 = vCalc.between(geo3, geo4, earthRadius);
        
        assertEquals(2260474, distance2);
        long distance3 = vCalc.between(geo3, geo3, earthRadius);
        assertEquals(0, distance3);
    }
}
