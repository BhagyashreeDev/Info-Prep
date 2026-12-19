import java.util.Arrays;

/**
 * Problem: Chamber Resonance Crystals (Infosys Dec 2026 In-Person Assessment)
 * Given N chambers with activation requirements c[] and target K, starting at level 0:
 *   - Activating chamber i requires current level >= c[i] and boosts level by +1.
 *   - Each pulse increases current level by +1.
 * Return the minimum pulses needed to activate at least K chambers.
 *
 * Sample Input:  c = [5, 0, 3, 10], K = 3
 * Sample Output: 3
 */
public class InfosysChamberResonance {
    public static void main(String[] args) {
        int[] c  = {5, 0, 3, 10};
        int k = 3;

        long minPulses = calculate(c, k);
        System.out.println("Pluses needed are: "+minPulses);
    }

    public static long calculate(int[] c, int k) {
        if (k <= 0) return 0; // Need 0 chambers -> 0 pulses
        if (c == null || k > c.length) return -1;

        // Optimal (Greedy + Ascending Sort) -> O(n log n) time : O(1) extra space
        // Every chamber gives the same +1 boost, so pick the K easiest requirements first.
        Arrays.sort(c);

        long pulses = 0;
        long level = 0;
        for (int i = 0; i < k; i++) {
            if (c[i] > level) {
                long needed = c[i] - level;
                pulses += needed; // Buy just enough pulses to unlock c[i]
                level += needed;
            }
            level++; // Activating chamber i boosts resonance level by +1
        }
        return pulses;
    }
}
