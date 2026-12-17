import java.util.Arrays;

/**
 * Problem: Gym Exercise (Infosys SP/DSE Asked)
 * Starting with energy E, you have N exercises where exercise i drains arr[i] energy.
 * Each unique exercise can be done at most 2 times. Return the minimum number of exercises
 * needed to drop energy <= 0, or -1 if impossible.
 *
 * Sample Input:  arr = [1, 2], energy = 6
 * Sample Output: 4  (2 + 2 + 1 + 1 = 6)
 */
public class GymExercise {
    public static void main(String[] args) {
        int[] machines = {1, 2};
        long energy = 6;
        int minExerciseNeeded = calculate(machines, energy);
        System.out.println("The minimum exercises needed to drain out the energy is: "+minExerciseNeeded);
    }

    public static int calculate(int[] arr, long energy) {
        if (energy <= 0) return 0; // Already tired at the start
        if (arr == null || arr.length == 0) return -1;
        int n = arr.length;

        // Optimal (Greedy + Descending Sort) -> O(n log n) time : O(1) extra space
        // Overshooting below 0 is allowed, so always pick the biggest energy drains first.
        Arrays.sort(arr);
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            // Each unique exercise can be performed at most 2 times
            for (int rep = 1; rep <= 2; rep++) {
                energy -= arr[i];
                count++;
                if (energy <= 0) return count; // Tired as soon as energy <= 0
            }
        }
        return -1; // Even doing every exercise twice was not enough
    }
}
