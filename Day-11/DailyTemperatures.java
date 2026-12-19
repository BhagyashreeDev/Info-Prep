import java.util.ArrayDeque;
import java.util.Arrays;

/**
 * Problem: Daily Temperatures (LeetCode #739)
 * Given daily temperatures[], return an array ans[] where ans[i] is the number
 * of days you must wait after day i for a strictly warmer temperature (0 if none).
 *
 * Sample Input:  temperatures = [75, 71, 69, 72, 76]
 * Sample Output: [4, 2, 1, 1, 0]
 */
public class DailyTemperatures {
    public static void main(String[] args) {
        int[] temperatures = {75, 71, 69, 72, 76};

        // Optimal (Monotonic Decreasing Stack) -> O(n) time : O(n) space
        // Each index is pushed once and popped at most once -> linear time despite nested while loop.
        int n = temperatures.length;
        int[] ans = new int[n];
        ArrayDeque<Integer> dq = new ArrayDeque<>(); // Stores INDICES of days still waiting for warmth

        for (int i = 0; i < n; i++) {
            // While today is strictly warmer than the top waiting day, resolve that waiting day
            while (!dq.isEmpty() && temperatures[i] > temperatures[dq.peek()]) {
                int prev = dq.pop();
                ans[prev] = i - prev; // Wait time = current index - waiting day's index
            }
            dq.push(i); // Push today's index to wait for a warmer future day
        }
        // Any indices left in dq never get a warmer day, and ans[] is already 0 by default.

        System.out.println("an array answer where answer[i] is how many days you must wait after day i to get a strictly warmer temperature: "+Arrays.toString(ans));

    }
}