/**
 * Problem: Max Consecutive Ones III (LeetCode #1004)
 * Given a binary array arr (0s and 1s) and an integer k, return the maximum
 * number of consecutive 1s if you can flip at most k zeros into 1s.
 * (Equivalent to: longest subarray with at most k zeros.)
 *
 * Sample Input:  arr = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0], k = 2
 * Sample Output: 6
 */
public class MaxConsecutiveOnesLength {
    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}; // {1, 0, 1, 1, 0} k=0
        int k = 2;

        int maxLen = getMaxConsecutiveOnesLength(arr, k);
        System.out.println("The max-length of consecutive 1s where k number of 0s we can flip: "+maxLen);
    }

    public static int getMaxConsecutiveOnesLength(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k < 0) return 0; // Guard empty/invalid input
        int n = arr.length;

        //Brute-force ->O(n2) : O(1)
        // int maxLen = 0;
        // for(int i=0; i<n; i++) {
        //     int count = 0;
        //     for(int j=i; j<n; j++) {
        //         if(arr[j] == 0) count++;
        //         if(count > k) break;

        //         maxLen = Math.max(maxLen, j-i+1);
        //     }
        // }
        // return maxLen;

        // Optimal (Variable Sliding Window) -> O(n) time : O(1) space
        int zeroes = 0;
        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            if (arr[right] == 0) zeroes++; // Used 1 flip for this zero

            // If we used more than k flips, shrink from left until a zero leaves the window
            while (zeroes > k) {
                if (arr[left] == 0) zeroes--; // Got 1 flip back
                left++; // Always move left forward even if arr[left] was 1
            }

            // Now [left .. right] has at most k zeros, so it's valid
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
