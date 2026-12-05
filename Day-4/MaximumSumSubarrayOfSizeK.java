/**
 * Problem: Max Sum Subarray of Size K (GFG / Fixed Sliding Window)
 * Given an integer array arr and an integer k, find the maximum sum
 * of any contiguous subarray of exact size k.
 *
 * Sample Input:  arr = [2, 1, 5, 1, 3, 2], k = 3
 * Sample Output: 9  (subarray [5, 1, 3])
 */
public class MaximumSumSubarrayOfSizeK {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};  // {-5, -2, -8, -1} k = 2
        int k = 3; // 9

        long maxSum = getMaximumSumSubarrayOfSizeK(arr, k);
        System.out.println("The maximum sum we get from all subarrays of window size k: "+maxSum);
    }

    public static long getMaximumSumSubarrayOfSizeK(int[] arr, int k) {
        int n = arr.length;
        if (n < k || k <= 0) return 0; // Guard: cannot form a valid window of size k

        //Brute-force -> O(n * k) : O(1)
        // long maxSum = Long.MIN_VALUE;  // min value becuase if -ve array means 0 > any -ve number
        // for(int i=0; i<=n-k; i++) {
        //     long sum = 0;
        //     for(int j=i; j<i+k; j++) {
        //         sum += arr[j];
        //     }
        //     maxSum = Math.max(maxSum, sum);
        // }
        // return maxSum;

        // Optimal (Fixed Sliding Window) -> O(n) time : O(1) space
        // Step 1: Sum the first window of k elements so we have a starting windowSum.
        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        // Start maxSum with windowSum (NOT 0!) so all-negative arrays still work properly.
        long maxSum = windowSum;

        // Step 2: Slide the box 1 step right at a time instead of re-adding middle elements.
        for (int i = k; i < n; i++) {
            // Add the new element entering on the right (+ arr[i])
            // and subtract the old element falling off on the left (- arr[i - k]).
            windowSum += arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }
}
