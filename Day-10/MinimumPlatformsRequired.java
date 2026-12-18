import java.util.Arrays;

/**
 * Problem: Minimum Platforms / Meeting Rooms II (GFG / Infosys-Asked)
 * Given arrival[] and departure[] times of n trains, find the minimum number
 * of platforms needed so no train waits (arr[i] == dep[j] still needs 2 platforms).
 *
 * Sample Input:  arr = [900, 940, 950, 1100, 1500, 1800], dep = [910, 1200, 1120, 1130, 1900, 2000]
 * Sample Output: 3
 */
public class MinimumPlatformsRequired {
    public static void main(String[] args) {
        int[] arrival = {900, 940, 950, 1100, 1500, 1800};
        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};

        int numberOfPlatformsNeeded = calculate(arrival, departure);
        System.out.println("The number of minimum platforms needed are: "+numberOfPlatformsNeeded);
    }

    public static int calculate(int[] arr, int[] dep) {
        if (arr == null || dep == null || arr.length == 0) return 0; // Guard empty input

        // Optimal (Sort Arrivals & Departures Separately + Two Pointers) -> O(n log n) time : O(1) space
        // Any freed platform works for any incoming train, so we only track event timestamps in order.
        Arrays.sort(arr);
        Arrays.sort(dep);
        int n = arr.length;

        int maxPlatforms = 0;
        int platforms = 0;
        int i = 0;
        int j = 0;

        while (i < n && j < n) {
            if (arr[i] <= dep[j]) { // Next event is an arrival (<= because same-minute needs a new platform)
                platforms++;
                maxPlatforms = Math.max(maxPlatforms, platforms);
                i++;
            } else {                // A train departed before the next arrival -> 1 platform freed
                platforms--;
                j++;
            }
        }
        return maxPlatforms;

    }
}
