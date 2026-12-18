import java.util.Arrays;

/**
 * Problem: Non-overlapping Intervals (LeetCode #435)
 * Given intervals [start, end], return the minimum number of intervals to remove
 * so the remaining intervals do not overlap.
 * (Touching endpoints like [1, 2] and [2, 3] do NOT overlap here.)
 *
 * Sample Input:  intervals = [[1, 2], [2, 3], [3, 4], [1, 3]]
 * Sample Output: 1  (remove [1, 3])
 */
public class NonOverlappingIntervals {
    public static void main(String[] args) {
        int[][] intervals = {
    {1, 2},
    {2, 3},
    {3, 4},
    {1, 3}
};   

    int noOfIntervalsToRemove = calculate(intervals);
    System.out.println("Number of intervals to erase, to keep only non overlapping intervals: "+noOfIntervalsToRemove);

    }

    public static int calculate(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0; // Guard empty input
        int n = intervals.length;

        // Optimal (Greedy: Sort by END time) -> O(n log n) time : O(1) extra space
        // Finishing earliest leaves maximum room for future non-overlapping intervals.
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int kept = 1;
        int prev = intervals[0][1];

        for (int i = 1; i < n; i++) {
            // >= (not >) because touching edges like [1, 2] and [2, 3] are allowed
            if (intervals[i][0] >= prev) {
                kept++;
                prev = intervals[i][1];
            }
        }

        // Minimum removals = total intervals - maximum intervals kept
        return n - kept;
    }
}
