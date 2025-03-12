package com.tco.misc;

import com.tco.requests.Places;
import com.tco.requests.Place;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class TestTourOptimizer {
    @Test
    @DisplayName("gilberte: tests TourOptimizer class exists")
    public void testOptimizerClassExists() {
        try{
            Class.forName("com.tco.misc.TourOptimizer");
        } catch (ClassNotFoundException e) {
            fail("TourOptimizer class does not exist");
        }
    }

@Test
@DisplayName("aidanch2: tests NoOptimizer")
public void testNearestNeighbor(){
    //proper order after Nearest Neighbor
    //Fort Collins: lat-> 40.59153 lon-> -105.07960
    //Greely: lat-> 40.40522 lon-> -104.64765
    //Dallas, Texas: lat-> 32.68501 lon-> -96.88505
    //Miami, Florida: lat-> 25.78984 lon-> -80.22734
    Place FortCollins = new Place("40.59153", "-105.07960");
    Place Miami = new Place("25.78984", "-80.22734");
    Place Greely = new Place(" 40.40522", "-104.64765");
    Place Dallas = new Place("32.68501", "-96.88505");
    Places places = new Places();
    
    places.add(FortCollins);
    places.add(Miami);
    places.add(Greely);
    places.add(Dallas);
    
    double earthRadius = 6378137;
    String formula = "vincenty";
    double response = 1.0;
    TourOptimizer optimizer = new NoOptimizer(places, earthRadius, formula, response);
    Places newPlaces = optimizer.construct();

    Place place1 = newPlaces.get(0);
    Place place2 = newPlaces.get(1);
    Place place3 = newPlaces.get(2);
    Place place4 = newPlaces.get(3);

    assertEquals(FortCollins, place1);
    assertEquals(Miami, place2);
    assertEquals(Greely, place3);
    assertEquals(Dallas, place4);
}

}
