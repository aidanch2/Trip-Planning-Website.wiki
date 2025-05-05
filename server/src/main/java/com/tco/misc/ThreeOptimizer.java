package com.tco.misc;
import com.tco.requests.Places;
import com.tco.requests.Place;
public class ThreeOptimizer extends TourOptimizer{

    long[][] distanceMatrix;
    public ThreeOptimizer(Places places, double earthRadius, String formula, double response){
        super(places, earthRadius, formula, response);
    }

    @Override
    public Places improve() {
        CalculatorFactory factory = new CalculatorFactory();
        DistanceCalculator calculator;
        try {
        calculator = factory.get(formula);
        } catch (BadRequestException e) {
            return places;
        }
        int n = places.size();

        if(n <= 3){
            return places;
        }

        distanceMatrix = createDistanceMatrix(calculator, n);

        //re-using part of Aidans code from 2opt class
        int[] route = new int[n+1];
        for(int i = 0; i < n; i++){
            route[i] = i;
        }
        route[n] = 0;

        threeOpt(route);
        Places newPlaces = new Places();
        for(int i = 0; i < n; i++){
            newPlaces.add(places.get(route[i]));
        }
        return newPlaces;

    }

    public void threeOpt(int[] route){
        int n = places.size();
        boolean improvement = true;
        int iterations = 0;
        int maxIterations = n * 100;
        while (improvement && iterations < maxIterations) {
            improvement = false;
            for(int i = 0; i <= n - 3; i++){
                for(int j = i + 1; j < n - 2; j++){
                    for(int k = j + 1; k <= n - 1; k++){
                        int reversals = threeOptReversals(route, i, j, k);
                        if(threeOptReverseI1J(reversals)){
                            swap(route, i + 1, j);
                        }
                        if(threeOptReverseJ1K(reversals)){
                            swap(route, j + 1, k);
                        }
                        if(threeOptReverseI1K(reversals)){
                            swap(route, i + 1, k);
                        }
                        if(reversals > 0){
                            improvement = true;
                        }
                    }
                }
            }
            iterations++;

        }



    }

    private boolean threeOptReverseI1J(int reversals){
        return (reversals & 0b001) > 0;
    }

    private boolean threeOptReverseJ1K(int reversals){
        return (reversals & 0b010) > 0;
    }
    private boolean threeOptReverseI1K(int reversals){
        return (reversals & 0b100) > 0;
    }

    private int threeOptReversals(int route[], int i, int j, int k){
        int n = places.size();
        int ip1 = i + 1;
        int jp1 = j + 1;
        int kp1;
        if(k == n){
            kp1 = 0;
        } else {
            kp1 = k + 1;
        }

        long dist_i_i1 = distanceMatrix[route[i]][route[ip1]];
        long dist_j_j1 = distanceMatrix[route[j]][route[jp1]];
        long dist_k_k1 = distanceMatrix[route[k]][route[kp1]];
        long dist_i_j = distanceMatrix[route[i]][route[j]];
        long dist_ip1_jp1 = distanceMatrix[route[ip1]][route[jp1]];
        long dist_j_k = distanceMatrix[route[j]][route[k]];
        long dist_jp1_kp1 = distanceMatrix[route[jp1]][route[kp1]];
        long dist_i_k = distanceMatrix[route[i]][route[k]];
        long dist_ip1_kp1 = distanceMatrix[route[ip1]][route[kp1]];
        long dist_i_jp1 = distanceMatrix[route[i]][route[jp1]];
        long dist_ip1_k = distanceMatrix[route[ip1]][route[k]];
        long dist_j_kp1 = distanceMatrix[route[j]][route[kp1]];

        //case 0: no change

        long original = dist_i_i1 + dist_j_j1 + dist_k_k1;
        long bestSave = 0;
        int bestCase = 0;

        //2-opt (i+1 to j)
        long case1 = dist_i_j + dist_ip1_jp1 + dist_k_k1;
        long savings1 = original - case1;
        if(savings1 > bestSave) {
            bestSave = savings1;
            bestCase = 0b001;
        }

        //2-opt (j+1 to k)
        long case2 = dist_i_i1 + dist_j_k + dist_jp1_kp1;
        long savings2 = original - case2;
        if(savings2 > bestSave) {
            bestSave = savings2;
            bestCase = 0b010;
        }
        //2-opt (i+1 to k)
        long case3 = dist_i_k + dist_ip1_kp1 + dist_j_j1;
        long savings3 = original - case3;
        if(savings3 > bestSave) {
            bestSave = savings3;
            bestCase = 0b100;
        }

        //3-opt (reverse i+1 to j and j+1 to k)
        long case4 = dist_i_j + dist_ip1_k + dist_jp1_kp1;
        long savings4 = original - case4;
        if(savings4 > bestSave) {
            bestSave = savings4;
            bestCase = 0b011;
        }

        //3-opt (reverse i+1 to j and i+1 to k)
        long case5 = dist_i_k + dist_ip1_jp1 + dist_j_kp1;
        long savings5 = original - case5;
        if(savings5 > bestSave || (savings5 == bestSave && bestCase < 0b101)) {
            bestSave = savings5;
            bestCase = 0b101;
        }

        //3-opt (reverse j+1 to k and i+1 to k)
        long case6 = dist_i_jp1 + dist_j_k + dist_ip1_kp1;
        long savings6 = original - case6;
        if(savings6 > bestSave || (savings6 == bestSave && bestCase < 0b110)) {
            bestSave = savings6;
            bestCase = 0b110;
        }

        //3-opt (reverse all three)
        long case7 = dist_i_jp1 + dist_ip1_k + dist_j_kp1;
        long savings7 = original - case7;
        if(savings7 > bestSave || (savings7 == bestSave && bestCase < 0b111)) {
            bestSave = savings7;
            bestCase = 0b111;
        }


        return bestCase;
    }
    //re-using Aidan's swap method from TwoOptimizer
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
        i1++; 
        k--;
        }
    }

}
