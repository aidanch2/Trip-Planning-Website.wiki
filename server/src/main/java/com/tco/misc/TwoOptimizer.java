
package com.tco.misc;
import com.tco.requests.Places;
import com.tco.requests.Place;
public class TwoOptimizer extends TourOptimizer {
    long[][] distanceMatrix;

    public TwoOptimizer(Places places, double earthRadius, String formula, double response){
        super(places, earthRadius, formula, response);
    }

    @Override
    public Places improve() {

        //start of emmas code snippet
        CalculatorFactory factory = new CalculatorFactory();
        DistanceCalculator calculator;
        try {
        calculator = factory.get(formula);
        } catch (BadRequestException e) {
            return places;
        }
        int n = places.size();

        if(n <= 2){
            return places;
        }

        distanceMatrix = createDistanceMatrix(calculator, n);
        //end of emmas code snippet


        int[] route = new int[n+1];
        for(int i = 0; i < n; i++){
            route[i] = i;
        }
        route[n] = 0;

        twoOpt(route);
        Places newPlaces = new Places();
        for(int x = 0; x < n; x++){
            newPlaces.add(places.get(route[x]));
        }
        return newPlaces;
    }


    public void twoOpt(int[] route){
        int n = places.size();
        boolean improvement = true;
        while(improvement){
            improvement = false;
            for(int i = 0; i <= n-3; i++){
                for(int k = i + 2; k <= n-1; k++){
                    if(improvement(route, i, k)){
                        swap(route, i+1, k);
                        improvement = true;
                    }
                }
            }
        }
        return;
    }

    public boolean improvement(int[] route, int i, int k){
        return distanceMatrix[route[i]][route[i+1]] + distanceMatrix[route[i+1]][route[k+1]] < distanceMatrix[route[i]][route[i+1]] + distanceMatrix[route[k]][route[k+1]];
    }

    public void swap(int[] route, int i1, int k){
        if(i1  == 0){
            i1++;
        }
        if(k == 0){
            k++;
        }

        if(k == route.length - 1){
            k--;
        }
        if(i1 == route.length - 1){
            i1--;
        }
        while(i1 < k){
        int temp = route[i1];
        route[i1] = route[k];
        route[k] = temp;
        i1++; k--;
        }
    }

    //this method was created by emma
    private long[][] createDistanceMatrix(DistanceCalculator calculator, int n) {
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

}