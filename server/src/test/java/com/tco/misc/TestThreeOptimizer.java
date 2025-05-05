package com.tco.misc;

import com.tco.requests.Places;
import com.tco.requests.Place;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;



public class TestThreeOptimizer {
    private double earthRadius = 6371.0;
    private String formula = "vincenty";
    private double response = 10.0;
    private DistanceCalculator calc;


    private long computeTourDistance(Places tour) {
        if (tour.size() <= 1) return 0;
        long totalDistance = 0;
        for (int i = 0; i < tour.size() - 1; i++) {
            totalDistance += calc.between(tour.get(i), tour.get(i + 1), earthRadius);
        }
        totalDistance += calc.between(tour.get(tour.size() - 1), tour.get(0), earthRadius);
        return totalDistance;
    }

    @Test
    @DisplayName("gilberte: test empty tour")
    public void testEmptyTour() throws BadRequestException{
        CalculatorFactory factory = new CalculatorFactory();

        calc = factory.get(formula);
        Places places = new Places();
        ThreeOptimizer optimizer = new ThreeOptimizer(places, earthRadius, formula, response);
        Places opt = optimizer.improve();
        assertEquals(0, opt.size(), "Tour should be empty");
    }

    @Test
    @DisplayName("gilberte: test 1 place")
    public void testOnePlace() throws BadRequestException {
        CalculatorFactory factory = new CalculatorFactory();
        calc = factory.get(formula);
        Places places = new Places();
        Place Denver = new Place("39.7392", "-104.9903");
        places.add(Denver);
        ThreeOptimizer optimizer = new ThreeOptimizer(places, earthRadius, formula, response);
        Places opt = optimizer.improve();
        assertEquals(1, opt.size(), "Tour should have 1 place");
        assertEquals(places.get(0), opt.get(0), "Place should not be changed");
    }


    @Test
    @DisplayName("gilberte: test 3 places")
    public void testThreePlaces() throws BadRequestException{

        CalculatorFactory factory = new CalculatorFactory();
        calc = factory.get(formula);
        Places places = new Places();
        Place FortCollins = new Place("40.59153", "-105.07960");
        Place Miami = new Place("25.78984", "-80.22734");
        Place Dallas = new Place("32.68501", "-96.88505");

        places.add(FortCollins);
        places.add(Miami);
        places.add(Dallas);
        ThreeOptimizer optimizer = new ThreeOptimizer(places, earthRadius, formula, response);
        Places opt = optimizer.improve();
        assertEquals(3, opt.size(), "Tour should have 3 places");
        assertTrue(opt.containsAll(places), "Optimized tour should contain all original places");
        assertEquals(computeTourDistance(places), computeTourDistance(opt), "tour distance should be same");
    }

    @Test
    @DisplayName("gilberte: test 4 places")
    public void testFourPlaces() throws BadRequestException{

        CalculatorFactory factory = new CalculatorFactory();
        calc = factory.get(formula);
        Places places = new Places();
        Place FortCollins = new Place("40.59153", "-105.07960");
        Place Miami = new Place("25.78984", "-80.22734");
        Place Greely = new Place(" 40.40522", "-104.64765");
        Place Dallas = new Place("32.68501", "-96.88505");
        places.add(FortCollins);
        places.add(Miami);
        places.add(Greely);
        places.add(Dallas);
        ThreeOptimizer optimizer = new ThreeOptimizer(places, earthRadius, formula, response);
        Places opt = optimizer.improve();
        assertEquals(4, opt.size(), "Tour should have 4 places");
        assertTrue(opt.containsAll(places), "Optimized tour should contain all original places");
        assertTrue(computeTourDistance(opt) <= computeTourDistance(places), "Optimized tour should be <= original");
    }

    @Test
    @DisplayName("gilberte: test 5 places")
    public void testFivePlaces() throws BadRequestException{

        CalculatorFactory factory = new CalculatorFactory();
        calc = factory.get(formula);
        Places places = new Places();
        Place FortCollins = new Place("40.59153", "-105.07960");
        Place Miami = new Place("25.78984", "-80.22734");
        Place Greely = new Place(" 40.40522", "-104.64765");
        Place Dallas = new Place("32.68501", "-96.88505");
        Place Denver = new Place("39.7392", "-104.9903");
        places.add(Denver);
        places.add(FortCollins);
        places.add(Miami);
        places.add(Greely);
        places.add(Dallas);
        ThreeOptimizer optimizer = new ThreeOptimizer(places, earthRadius, formula, response);
        Places opt = optimizer.improve();
        assertEquals(5, opt.size(), "Tour should have 5 places");
        assertTrue(opt.containsAll(places), "Optimized tour should contain all original places");
        assertTrue(computeTourDistance(opt) <= computeTourDistance(places), "Optimized tour should be <= original");
    }

    @Test
    @DisplayName("gilberte test invalid formula")

    public void testInvalidFormula() throws BadRequestException {
        Places places = new Places();
        Place FortCollins = new Place("40.59153", "-105.07960");

        places.add(FortCollins);
        ThreeOptimizer optimizer = new ThreeOptimizer(places, earthRadius, "invalid", response);
        Places opt = optimizer.improve();
        assertEquals(places, opt, "Should return original places");
    }
}
