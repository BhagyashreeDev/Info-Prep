
public class MaximumSubarraySum {
    public static void main(String[] args) {
        int[] arr = new int[] {-2,1,-3,4,-1,2,1,-5,4};

        int sum = maximumSubarraySum(arr);
        System.out.println("The maximum sum we get from an subarray is: "+sum);
    }

    static int maximumSubarraySum(int[] arr) {
        int n = arr.length;

        //Brute-Force -> O(n3) / O(n2) : O(1)
        // int maxSum = Integer.MIN_VALUE;
        // for(int i=0; i<n; i++) {
        //     int sum = 0;
        //     for(int j=i; j<n; j++) {
        //         // int sum = 0;
        //         // for(int k=i; k<=j; k++) {
        //         //     sum += arr[k];
        //         // }
        //         sum += arr[j];

        //         maxSum = Math.max(maxSum, sum);
        //     }
        // }
        // return maxSum;

        // Kadane's Algo -> O(n) time : O(1) space
        // Core intuition: At each element, choose the better of:
        //   1) Extending the current subarray (currentSum + arr[i])
        //   2) Throwing away negative baggage and starting fresh at arr[i]
        // Note: Start at arr[0] (never 0) so all-negative arrays still work.
        if (n == 0) return 0;

        int currentSum = arr[0];
        int maxSum = arr[0];
        for (int i = 1; i < n; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]); // Drop negative prefix or extend
            maxSum = Math.max(currentSum, maxSum);              // Track best subarray sum seen so far
        }
        return maxSum;
    }
}
