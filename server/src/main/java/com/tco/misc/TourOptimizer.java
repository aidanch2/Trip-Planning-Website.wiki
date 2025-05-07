package com.tco.misc;
import com.tco.requests.Places;

public abstract class TourOptimizer {
    protected Places places;
    protected double earthRadius;
    protected String formula;
    protected double response;

    private static final long MILLIS_PER_SECOND = 1000;

    public TourOptimizer(Places places, Double earthRadius, String formula, Double response) {
        this.places = places;
        this.earthRadius = earthRadius;
        this.formula = formula;
        this.response = response;
    }

    public Places construct() {
        if (places.size() <= 1) {
            return places;
        }
      
        CalculatorFactory factory = new CalculatorFactory();
        DistanceCalculator calculator;

        try {
        calculator = factory.get(formula);
        } catch (BadRequestException e) {
            return places;
        }

        int n = places.size();
        long[][] distanceMatrix = createDistanceMatrix(calculator, n);
        int[] tour = new int[n];
        int[] bestTour = new int[n];
        long bestDistance = Long.MAX_VALUE;
        boolean[] unvisited = new boolean[n];
        long startTime = System.currentTimeMillis();

        for(int start = 0; start < n && withinTime(startTime); start++) {
            for(int i = 0; i < n; i++) {
                unvisited[i] = true;
            }
            tour[0] = start;
            unvisited[start] = false;
            
            for(int i = 1; i < n; i++) {
                int lastCity = tour[i - 1];
                int nearest = -1;
                long minDist = Long.MAX_VALUE;
                for(int j = 0; j < n; j++) {
                    if(unvisited[j] && distanceMatrix[lastCity][j] < minDist) {
                        minDist = distanceMatrix[lastCity][j];
                        nearest = j;
                    }
                }
                tour[i] = nearest;
                unvisited[nearest] = false;
            }
            long totalDistance = 0;
            for(int i = 0; i < n - 1; i++){
                totalDistance += distanceMatrix[tour[i]][tour[i+1]];
                
            }
            totalDistance += distanceMatrix[tour[n - 1]][tour[0]];

            if(totalDistance < bestDistance){
                bestDistance = totalDistance;
                System.arraycopy(tour, 0, bestTour, 0, n);
            }
        }
        Places result = new Places();
        for(int i = 0; i < n; i++){
            result.add(places.get(bestTour[i]));
            
        }
        this.places = result;
        return improve();
    }

    //helper method for creating the distance matrix
    protected long[][] createDistanceMatrix(DistanceCalculator calculator, int n) {
        long[][] distanceMatrix = new long[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(i == j){
                    distanceMatrix[i][j] = 0;
                } else {
                    distanceMatrix[i][j] = calculator.between(places.get(i), places.get(j), earthRadius); 
                }
            }
        }
        return distanceMatrix;
    }

    //helper method to check response time
    private boolean withinTime(long startTime) {
        long timeLimit = (long) (response * MILLIS_PER_SECOND);
        return (System.currentTimeMillis() - startTime) < timeLimit;
    }

    public Places improve() {
        return places;
    }
}
