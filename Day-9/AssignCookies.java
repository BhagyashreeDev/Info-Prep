import java.util.Arrays;

/**
 * Problem: Assign Cookies (LeetCode #455)
 * Given children's greed factors g[] and cookie sizes s[], each child gets at most 1 cookie
 * and is satisfied if s[j] >= g[i]. Return the maximum number of satisfied children.
 *
 * Sample Input:  g = [1, 2, 3], s = [1, 1]
 * Sample Output: 1
 */
public class AssignCookies {
    public static void main(String[] args) {
        int[] g = {1, 2, 3};
        int[] s = {1, 1};

        int numberOfChildrenSatisfied = calculate(g, s);
        System.out.println("The number of children we can satisfy is: "+numberOfChildrenSatisfied);
    }

    public static int calculate(int[] g, int[] s) {
        if (g == null || s == null || g.length == 0 || s.length == 0) return 0; // Guard empty input

        // Optimal (Greedy + Sorting) -> O(N log N + M log M) time : O(1) extra space
        // Sort both so we match the least greedy child with the smallest cookie that fits.
        Arrays.sort(g);
        Arrays.sort(s);

        int child = 0;
        int cookie = 0;

        while (child < g.length && cookie < s.length) {
            if (s[cookie] >= g[child]) {
                child++; // Current cookie satisfies this child; move to next child
            }
            cookie++; // Cookie is either used or too small for any remaining child; move on
        }
        return child;
    }
}
