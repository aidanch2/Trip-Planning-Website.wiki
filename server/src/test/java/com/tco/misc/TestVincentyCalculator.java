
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
        double earthRadius = 6378137;    
        Place geo1 = new Place("-33.86960", "151.20695");
        Place geo2 = new Place("-37.81753", "144.96715");
        VincentyCalculator vCalc = new VincentyCalculator();
        long distance = vCalc.between(geo1, geo2, earthRadius);
        assertEquals(713601, distance);
        Place geo3 = new Place("90", "-180");
        Place geo4 = new Place("-90", "-180");
        long distance2 = vCalc.between(geo3, geo4, earthRadius);
        
        assertEquals(20003931, distance2);
    }
}
