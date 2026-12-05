
public class MaximumSumSubarrayOfSizeK {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};  // {-5, -2, -8, -1} k = 2
        int k = 3; // 9

        long maxSum = getMaximumSumSubarrayOfSizeK(arr, k);
        System.out.println("The maximum sum we get from all subarrays of window size k: "+maxSum);
    }

    public static long getMaximumSumSubarrayOfSizeK(int[] arr, int k) {
        int n = arr.length;
        if (n < k || k <= 0) return 0; // Guard invalid window size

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

        //Sliding Window -> O(n) : O(1)
        long windowSum = 0;
        for(int i=0; i<k; i++) {
            windowSum += arr[i];
        }

        long maxSum = windowSum;
        for(int i=k; i<n; i++) {
            windowSum += arr[i] - arr[i-k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }
}
