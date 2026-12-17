import java.util.Arrays;

/**
 * Problem: RPG Monsters (Infosys SP/DSE Asked)
 * Starting with experience E, each monster i requires exp >= power[i] to defeat
 * and rewards bonus[i] experience (>= 0). You can fight in any order.
 * Return the maximum number of monsters you can defeat.
 *
 * Sample Input:  power = [101, 100, 304], bonus = [100, 1, 524], energy = 100
 * Sample Output: 2
 */
public class RPGMonster {
    public static void main(String[] args) {
        int[] monsterPower = {101, 100, 304};
        int[] bonus = {100, 1, 524};
        long energy = 100;

        int numberOfMonsters = calculate(monsterPower, bonus, energy);
        System.out.println("Number of monsters defeated: "+numberOfMonsters);
    }

    public static int calculate(int[] power, int[] bonus, long energy) {
        if (power == null || bonus == null || power.length == 0) return 0; // Guard empty input
        int n = power.length;

        // Optimal (Pair + Custom Sort + Greedy) -> O(n log n) time : O(n) space
        // Step 1: Pair {power[i], bonus[i]} together so bonuses stay linked to their monster after sorting.
        int[][] monsters = new int[n][2];
        for (int i = 0; i < n; i++) {
            monsters[i][0] = power[i];
            monsters[i][1] = bonus[i];
        }

        // Step 2: Sort weakest monster first (bonus >= 0 never hurts, only unlocks harder monsters).
        Arrays.sort(monsters, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 3: Defeat weakest to strongest; stop as soon as exp < monster power.
        int defeated = 0;
        for (int i = 0; i < n; i++) {
            if (energy >= monsters[i][0]) {
                defeated++;
                energy += monsters[i][1]; // Use long energy to prevent int overflow on large bonuses
            } else {
                break; // Cannot beat this monster -> cannot beat any stronger ones either
            }
        }
        return defeated;
    }
}
