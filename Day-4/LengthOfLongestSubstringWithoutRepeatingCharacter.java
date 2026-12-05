import java.util.HashSet;

/**
 * Problem: Longest Substring Without Repeating Characters (LeetCode #3)
 * Given a string s, find the length of the longest continuous substring
 * that contains no duplicate characters.
 *
 * Sample Input:  s = "pwwkew"
 * Sample Output: 3  (substring "wke")
 */
public class LengthOfLongestSubstringWithoutRepeatingCharacter {
    public static void main(String[] args) {
        String s = "pwwkew"; //wke - 3

        int maxLen = getLengthOfLongestSubstringWithoutRepeatingCharacter(s);
        System.out.println("The Length Of Longest Substring Without Repeating Character from string s is: "+maxLen);
    }

    public static int getLengthOfLongestSubstringWithoutRepeatingCharacter(String s) {
        if (s == null || s.isEmpty()) return 0; // Guard: empty or null string has length 0
        int n = s.length();

        //Brute-Force -> O(n2) : O(n)
        // int maxLen = 0;
        // for(int i=0; i<n; i++) {
        //     HashSet<Character> set = new HashSet<>();
        //     for(int j=i; j<n; j++) {
        //         char c = s.charAt(j);
                
        //         if(set.contains(c)) {
        //             break;
        //         }

        //         set.add(c);
        //         maxLen = Math.max(maxLen, j-i+1);
        //     }
        // }
        // return maxLen;

        // Optimal (Variable Sliding Window) -> O(n) time : O(n) space
        // Why O(n) even with a while loop? Each character enters the set once and leaves at most once.
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < n; right++) {
            char c = s.charAt(right);

            // Shrink window from the left until the duplicate copy of 'c' is removed
            // (so we keep any valid unique characters that came after the old 'c').
            while (set.contains(c)) {
                set.remove(s.charAt(left));
                left++;
            }

            // Now [left .. right] is guaranteed to have all unique characters.
            set.add(c);
            maxLen = Math.max(maxLen, right - left + 1); // +1 because both endpoints are included
        }
        return maxLen;

    }
}
