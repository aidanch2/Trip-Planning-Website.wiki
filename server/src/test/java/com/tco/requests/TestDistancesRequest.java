package com.tco.requests;
import com.tco.misc.DistanceCalculator;
import com.tco.misc.VincentyCalculator;
import com.tco.misc.CosinesCalculator;
import com.tco.misc.BadRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


public class TestDistancesRequest {
    Places places;
    DistancesRequest request;

    @BeforeEach
    public void initializeTestCases() throws BadRequestException{
        places = new Places();

        places.add(new Place("40.498034", "-107.293353"));
        places.add(new Place("-28.758788", "-57.105128"));

    }

    @Test
    @DisplayName("edwardd: test the addReturnDistance feature")
    public void testAddReturnDistance() throws BadRequestException{
        places.add(new Place("-25.924844", "139.584431"));
        places.add(new Place("43.959803", "11.732803"));

        double earthRadius = 7543.0;
        request = new DistancesRequest(earthRadius, "haversine", places, "distance");
        
        request.buildResponse();
        
        Distances distances = request.distances;
        assertEquals(4, distances.size());
        
        assertEquals(10443L, distances.get(3));
    }

    @Test
    @DisplayName("laurena0: test the selectCalculator method with cosines")
    public void testSelectCalculatorCosines() throws BadRequestException {
        double earthRadius = 7543.0;
        String formula = "cosines";
        request = new DistancesRequest(earthRadius, formula, places, "distance");
        
        DistanceCalculator selectedCalculator = request.selectCalculator(formula);
        assertTrue(selectedCalculator instanceof CosinesCalculator, "The formula cosines should be the calculator created");
    }
    
    @Test
    @DisplayName("edwardd: test the build response feature with two distances")
    public void testBuildResponseWithTwoPlaces() throws BadRequestException{

        Double earthRadius = 7543.0;
        request = new DistancesRequest(earthRadius, "haversine", places, "distance");
        
        request.buildResponse();
        
        Distances distances = request.distances;
        assertEquals(2, distances.size());
        
        assertEquals(10984L, distances.get(0));
    }

    @Test
    @DisplayName("adelleva: Testing that the refactoring for it to use a formula from CalculatorFactory worked")
    public void testCalculatorSelection() throws BadRequestException {
        Double earthRadius = 7543.0;
        String formula = "vincenty";
        Places places = new Places();
        DistancesRequest request = new DistancesRequest(earthRadius, formula, places, "distances");
        DistanceCalculator calculator = request.selectCalculator(formula);
        
        assertNotNull(calculator, "There should be a calculator");
        assertTrue(calculator instanceof DistanceCalculator, "There exists a calculator");
    }

}
