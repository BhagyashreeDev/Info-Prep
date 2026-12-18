import java.util.Arrays;

/**
 * Problem: Meeting Rooms I / Can Attend All Meetings (GFG / LeetCode #252 equivalent)
 * Given meetings [start, end], return true if a person can attend all meetings
 * without any overlap (touching endpoints like [1, 4] and [4, 7] are allowed).
 *
 * Sample Input:  meetings = [[1, 4], [10, 15], [7, 10]]
 * Sample Output: true
 */
public class CanAttendMeeting {
    public static void main(String[] args) {
        int[][] meetings = {{1, 4}, {10, 15}, {7, 10}};

        int n = meetings.length;
        if (n <= 1) {
            System.out.println("Can they attend all meetings: true");
            return;
        }

        // Optimal (Sort by Start Time) -> O(n log n) time : O(1) extra space
        // Once sorted by start, check if every meeting starts at or after the previous one ends.
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));
        int prev = meetings[0][1];
        int canAttendCount = 1;

        for (int i = 1; i < n; i++) {
            if (meetings[i][0] >= prev) { // >= because touching at exact boundary is valid
                canAttendCount++;
                prev = meetings[i][1];
            } else {
                break; // Early exit: one clash already means we cannot attend all meetings
            }
        }

        boolean canAttendAll = (canAttendCount == n);
        System.out.println("Can they attend all meetings: " + canAttendAll);
    }
}