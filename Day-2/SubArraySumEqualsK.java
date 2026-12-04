import java.util.HashMap;

public class SubArraySumEqualsK {
    public static void main(String[] args) {
        int[] arr = new int[] {1, 2, 3, -3, 4, 1}; //[0,1,0,3,12]  //[0, -5, 2]
        int k = 3;

        int count = subArraySumEqualsK(arr, k);
        System.out.println("The total number of subarrays of sum k are: "+count);
    }

    static int subArraySumEqualsK(int[] arr, int k) {
        int n = arr.length;

        // Brute-Force -> o(n2) : O(1)
        // int count = 0;
        // for(int i=0;i<n;i++) {
        //     int sum = 0;
        //     for(int j=i;j<n;j++) {
        //         sum += arr[j];

        //         if (sum == k) count++;
        //     }
        // }
        // return count;

        // Optimal (Prefix Sum + HashMap) -> O(n) time : O(n) space
        // Core intuition: If total from 0..i is currSum, we need an earlier prefix of sum (currSum - k)
        // to chop off from the front so the remaining tail subarray sums to k.
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Empty prefix before index 0 has sum 0 (seen once; catches subarrays starting at 0)

        int count = 0;
        int currSum = 0;
        for (int i = 0; i < n; i++) {
            currSum += arr[i];

            // Check (currSum - k) BEFORE putting currSum (prevents empty self-match when k == 0)
            int previousSum = currSum - k;
            if (map.containsKey(previousSum)) {
                count += map.get(previousSum); // Add all earlier occurrences (not '='!)
            }

            map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        }
        return count;
    }
    
}
