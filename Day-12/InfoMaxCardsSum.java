import java.util.*;

/**
 * Problem: Maximum Sum of Cards (Infosys Dec 2026 Pattern)
 * Pick exactly T cards from either the left end or right end of cards[],
 * taking at most R cards from the right end. Maximize the total sum.
 *
 * Sample Input:  cards = [1, 2, 3, 4, 5, 6, 1], T = 3, R = 2
 * Sample Output: 8  (pick [1] from left + [6, 1] from right)
 */
public class InfoMaxCardsSum {
    public static void main(String[] args) {
        int[] cards = {1, 2, 3, 4, 5, 6, 1};
        int T = 3;
        int R = 2;

        // Optimal (Prefix Sum) -> O(n) time : O(n) space
        // If we take i cards from the right, we MUST take (T - i) cards from the left.
        int n = cards.length;
        long[] prefix = new long[n + 1]; // Use long to prevent int overflow on large card values

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + cards[i];
        }

        long max = Long.MIN_VALUE; // Safe even when all card values are negative
        int maxRight = Math.min(R, T); // Guard: cannot take more than T cards from the right!

        for (int i = 0; i <= maxRight; i++) {
            int left = T - i;
            long leftSum = prefix[left];
            long rightSum = prefix[n] - prefix[n - i];
            max = Math.max(max, leftSum + rightSum);
        }
        
        System.out.println("The max Sum: "+max);
    }
}
