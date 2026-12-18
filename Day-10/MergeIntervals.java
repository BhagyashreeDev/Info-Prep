import java.util.ArrayList;
import java.util.Arrays;

/**
 * Problem: Merge Intervals (LeetCode #56)
 * Given an array of intervals [start, end], merge all overlapping intervals
 * and return the remaining non-overlapping intervals.
 * (Touching endpoints like [1, 4] and [4, 5] DO merge into [1, 5].)
 *
 * Sample Input:  intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]
 * Sample Output: [[1, 6], [8, 10], [15, 18]]
 */
public class MergeIntervals {
    public static void main(String[] args) {
        int[][] intervals = {
                                        {1, 3},
                                        {2, 6},
                                        {8, 10},
                                        {15, 18}
                                    }; 

        if (intervals.length == 0) {
            System.out.println("The merged intervals are: []");
            return;
        }

        // Optimal (Sort by Start + Single Pass) -> O(n log n) time : O(n) space
        // Step 1: Sort by start time so all overlapping intervals sit next to each other.
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        ArrayList<int[]> merged = new ArrayList<>();
        int[] current = intervals[0];
        merged.add(current);

        // Step 2: Merge overlapping neighbors or start a new disjoint block.
        for (int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];

            if (next[0] <= current[1]) {
                // Overlap! Use Math.max to handle nested intervals like [1, 4] and [2, 3].
                current[1] = Math.max(current[1], next[1]);
            } else {
                // No overlap -> start a new interval block.
                current = next;
                merged.add(next);
            }
        }

        String str = Arrays.deepToString(merged.toArray(new int[merged.size()][]));
        
        System.out.println("The merged intervals are: "+str);

    }
}
