
package com.tco.misc;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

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
}
