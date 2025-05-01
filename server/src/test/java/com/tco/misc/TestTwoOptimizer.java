package com.tco.misc;

import com.tco.requests.Places;
import com.tco.requests.Place;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


public class TestTwoOptimizer {
@Test
@DisplayName("aidanch2: tests TwoOptimizer")
public void testTwoOptimizer(){
    //these coordinates form a star, the output should either have the upper left on the second index or the upper right
    Place Head = new Place("48.30784", "-98.79223");
    Place upperLeft = new Place("42.76997", "-102.95729");
    Place upperRight = new Place("43.18417", "-93.14620");
    Place lowerLeft = new Place("39.81677", "-99.94572");
    Place lowerRight = new Place("39.63302", "-96.22120");
    Places places = new Places();
    
    places.add(Head);
    places.add(upperLeft);
    places.add(upperRight);
    places.add(lowerLeft);
    places.add(lowerRight);
    
    double earthRadius = 6378137;
    String formula = "vincenty";
    double response = 1.0;
    TourOptimizer optimizer = new TwoOptimizer(places, earthRadius, formula, response);
    Places newPlaces = new Places();
    try {
    newPlaces = optimizer.improve();
    } catch (Exception e) {
        e.printStackTrace();
    }

    assertEquals(5, newPlaces.size());


    assertEquals(Head, newPlaces.get(0));
    assertEquals(upperRight, newPlaces.get(1));
    assertEquals(lowerRight, newPlaces.get(2));
    assertEquals(lowerLeft, newPlaces.get(3));
    assertEquals(upperLeft, newPlaces.get(4));



    Places places2 = new Places();
    
    places2.add(Head);
    places2.add(lowerLeft);
    places2.add(lowerRight);
    places2.add(upperLeft);
    places2.add(upperRight);
    

    Places newPlaces2 = new Places();
    try {
    newPlaces2 = optimizer.improve();
    } catch (Exception e) {
        e.printStackTrace();
    }

    assertEquals(5, newPlaces2.size());


    assertEquals(Head, newPlaces2.get(0));
    assertEquals(upperRight, newPlaces2.get(1));
    assertEquals(lowerRight, newPlaces2.get(2));
    assertEquals(lowerLeft, newPlaces2.get(3));
    assertEquals(upperLeft, newPlaces2.get(4));


}
}







