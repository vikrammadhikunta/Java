import java.util.Arrays;
import java.util.Comparator;

public class FractKnapsack {

    public static void main(String[] args) {
        int[] val = {60, 100, 120};
        int[] weight = {10, 20, 30};
        int capacity = 50;

        double[][] ratio = new double[val.length][2]; // Only need value/weight and index
        for (int i = 0; i < val.length; i++) {
            ratio[i][0] = val[i] / (double) weight[i]; // Calculate value/weight ratio
            ratio[i][1] = i; // Store the original index for reconstruction
        }

        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[0])); // Sort by ratio descending

        int finalPrice = 0;
        for (int i = val.length - 1; i >= 0; i--) {
            int idx = (int) ratio[i][1]; // Retrieve original index
            if (weight[idx] <= capacity) {
                finalPrice += val[idx];
                capacity -= weight[idx];
            } else {
                finalPrice += ratio[i][0] * capacity; // Use remaining capacity efficiently
                capacity = 0;
            }
        }

        System.out.println("Maximum value obtainable: " + finalPrice);
    }
}
