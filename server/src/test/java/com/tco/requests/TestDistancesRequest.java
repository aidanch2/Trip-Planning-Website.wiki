// package com.tco.requests;
// import com.tco.misc.DistanceCalculator;
// import com.tco.misc.VincentyCalculator;
// import com.tco.misc.CosinesCalculator;
// import com.tco.misc.BadRequestException;
// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.DisplayName;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertTrue;


// public class TestDistancesRequest {
//     Places places;
//     DistancesRequest request;

//     @BeforeEach
//     public void initializeTestCases() throws BadRequestException{
//         places = new Places();

//         places.add(new Place("40.498034", "-107.293353"));
//         places.add(new Place("-28.758788", "-57.105128"));

//     }

//     @Test
//     @DisplayName("edwardd: test the build response feature with two distances")
//     public void testBuildResponseWithTwoPlaces() throws BadRequestException{

//         Double earthRadius = 7543.0;
//         request = new DistancesRequest(earthRadius, "haversine", places, "distance");
        
//         request.buildResponse();
        
//         Distances distances = request.distances;
//         assertEquals(1, distances.size());
        
//         assertEquals(10984L, distances.get(0));
//     }

//     @Test
//     @DisplayName("edwardd: test the build response distances ArrayList is empty if not enough places")
//     public void testBuildResponseWithOnePlace() throws BadRequestException{
//         places.remove(1);
//         Double earthRadius = 7543.0;
//         request = new DistancesRequest(earthRadius, "vincenty", places, "distance");
        
//         request.buildResponse();

//         assertTrue(request.distances.isEmpty());
//     }

//     @Test
//     @DisplayName("edwardd: test the selectCalculator method with an empty string")
//     public void testSelectCalculator() throws BadRequestException {
//         places.remove(1);
//         Double earthRadius = 7543.0;
//         String formula = " ";
//         request = new DistancesRequest(earthRadius, formula, places, "distance");
        
//         // Directly call the now-accessible selectCalculator method.
//         DistanceCalculator calculator = request.selectCalculator(formula);
        
//         // Assert that the default calculator is a VincentyCalculator.
//         assertTrue(calculator instanceof VincentyCalculator, "The default calculator should be the VincentyCalculator.");
//     }

//     @Test
//     @DisplayName("edwardd: test the addReturnDistance feature")
//     public void testAddReturnDistance() throws BadRequestException{
//         places.add(new Place("-25.924844", "139.584431"));
//         places.add(new Place("43.959803", "11.732803"));

//         Double earthRadius = 7543.0;
//         request = new DistancesRequest(earthRadius, "haversine", places, "distance");
        
//         request.buildResponse();
        
//         Distances distances = request.distances;
//         assertEquals(4, distances.size());
        
//         assertEquals(10443L, distances.get(3));
//     }

//     @Test
//     @DisplayName("laurena0: test the selectCalculator method with cosines")
//     public void testSelectCalculatorCosines() throws BadRequestException {
//         Double earthRadius = 7543.0;
//         String formula = "cosines";
//         request = new DistancesRequest(earthRadius, formula, places, "distance");
        
//         DistanceCalculator selectedCalculator = request.selectCalculator(formula);
//         assertTrue(selectedCalculator instanceof CosinesCalculator, "The formula cosines should be the calculator created");
//     }
    

// }
