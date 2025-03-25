package com.tco.misc;

import com.tco.requests.Places;
import com.tco.requests.Place;
import com.tco.misc.BadRequestException;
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
@DisplayName("gilberte: test empty places")
public void testEmptyPlaces() throws BadRequestException{
    Places places = new Places();
    double earthRadius = 6378137;
    String formula = "vincenty";
    double response = 1.0;
    TourOptimizer optimizer = new TourOptimizer(places, earthRadius, formula, response) {
    };
    Places result = optimizer.construct();
    assertEquals(0, result.size());

}

@Test
@DisplayName("gilberte: test one place")
public void testOnePlaces() throws BadRequestException{
    Places places = new Places();
    Place FortCollins = new Place("40.59153", "-105.07960");
    places.add(FortCollins);
    double earthRadius = 6378137;
    String formula = "vincenty";
    double response = 1.0;
    TourOptimizer optimizer = new TourOptimizer(places, earthRadius, formula, response) {
    };
    Places result = optimizer.construct();
    assertEquals(1, result.size(), "One place should return one place.");
    assertEquals(FortCollins, result.get(0), "One place should match input place");

}
@Test
@DisplayName("gilberte: test NN with 3 places")
public void testNNThreePlaces() throws BadRequestException{
    Places places = new Places();
    Place FortCollins = new Place("40.59153", "-105.07960");
    Place Miami = new Place("25.78984", "-80.22734");
    Place Greeley = new Place(" 40.40522", "-104.64765");
    places.add(FortCollins);
    places.add(Miami);
    places.add(Greeley);

    double earthRadius = 6378137;
    String formula = "vincenty";
    double response = 1.0;
    TourOptimizer optimizer = new TourOptimizer(places, earthRadius, formula, response) {
    };
    Places result = optimizer.construct();

    assertEquals(3, result.size(), "Should return three places.");
    assertTrue(result.contains(FortCollins) && result.contains(Greeley) && result.contains(Miami), "Result should contain all input places");

    CalculatorFactory factory = new CalculatorFactory();
    DistanceCalculator calculator = factory.get(formula);
    long totalDistance = calculator.between(result.get(0), result.get(1), earthRadius) + calculator.between(result.get(1), result.get(2), earthRadius) + calculator.between(result.get(2), result.get(0), earthRadius);

    long subOptimalTour = calculator.between(FortCollins, Miami, earthRadius) + calculator.between(Miami, Greeley, earthRadius) + calculator.between(Greeley, FortCollins, earthRadius);
    assertTrue(totalDistance <= subOptimalTour, "NN should calculate a tour at least as good as the suboptimal tour");

    assertEquals(FortCollins, result.get(0));
    assertEquals(Greeley, result.get(1));
    assertEquals(Miami, result.get(2));
}

@Test
@DisplayName("gilberte: test NN with 4 places")
public void testNNFourPlaces() throws BadRequestException{
    Places places = new Places();
    Place FortCollins = new Place("40.59153", "-105.07960");
    Place Miami = new Place("25.78984", "-80.22734");
    Place Greeley = new Place(" 40.40522", "-104.64765");
    Place Dallas = new Place("32.68501", "-96.88505");
    places.add(FortCollins);
    places.add(Miami);
    places.add(Greeley);
    places.add(Dallas);

    double earthRadius = 6378137;
    String formula = "vincenty";
    double response = 1.0;
    TourOptimizer optimizer = new TourOptimizer(places, earthRadius, formula, response) {
    };
    Places result = optimizer.construct();

    assertEquals(4, result.size(), "Should return four places.");
    assertTrue(result.contains(FortCollins) && result.contains(Greeley) && result.contains(Miami) && result.contains(Dallas), "Result should contain all input places");

    CalculatorFactory factory = new CalculatorFactory();
    DistanceCalculator calculator = factory.get(formula);
    long totalDistance = calculator.between(result.get(0), result.get(1), earthRadius) + calculator.between(result.get(1), result.get(2), earthRadius) + calculator.between(result.get(2), result.get(3), earthRadius) + calculator.between(result.get(3), result.get(0), earthRadius);

    long subOptimalTour = calculator.between(FortCollins, Miami, earthRadius) + calculator.between(Miami, Greeley, earthRadius) + calculator.between(Greeley, Dallas, earthRadius) + calculator.between(Dallas, FortCollins, earthRadius);
    assertTrue(totalDistance <= subOptimalTour, "NN should calculate a tour at least as good as the suboptimal tour");

    assertEquals(Greeley, result.get(0));
    assertEquals(FortCollins, result.get(1));
    assertEquals(Dallas, result.get(2));
    assertEquals(Miami, result.get(3));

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
