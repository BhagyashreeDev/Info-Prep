import java.util.Arrays;

/**
 * Problem: Valid Anagram (LeetCode #242)
 * Given two lowercase strings s and t, return true if t is an anagram of s
 * (same characters with the exact same frequencies, possibly in a different order).
 *
 * Sample Input:  s = "anagram", t = "nagaram"
 * Sample Output: true
 */
class Anagram {
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";

        boolean isAnagram = checkForAnagram(s, t);
        System.out.println("Does the s and t are anagram or not: "+isAnagram);
    }

    public static boolean checkForAnagram(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) return false; // Different lengths can never be anagrams

        // Brute-Force (Sorting) -> O(N log N) time : O(N) space
        // char[] a1 = s.toCharArray();
        // char[] a2 = t.toCharArray();
        // Arrays.sort(a1);
        // Arrays.sort(a2);
        // return Arrays.equals(a1, a2); // Never use == or .equals() on arrays (checks address, not contents)

        // Optimal (26-Bucket Frequency Array) -> O(N) time : O(1) space (fixed 26 ints)
        // Note: Assumes lowercase English letters 'a'..'z' (use HashMap<Character, Integer> if mixed chars/symbols).
        int[] count = new int[26];

        int n = s.length();
        for (int i = 0; i < n; i++) {
            count[s.charAt(i) - 'a']++; // Each letter in s adds +1 to its bucket
            count[t.charAt(i) - 'a']--; // Each letter in t cancels -1 from its bucket
        }

        for (int c : count) {
            if (c != 0) return false; // Non-zero bucket means character frequencies did not match
        }
        return true;
    }
}