/**
 * Problem: Single Number (LeetCode #136)
 * Given a non-empty integer array where every element appears twice except one,
 * find and return that single element in O(n) time and O(1) extra space.
 *
 * Sample Input:  arr = [4, 1, 2, 1, 2]
 * Sample Output: 4
 */
public class SingleNumber {
    public static void main(String[] args) {
        int[] arr = {4, 1, 2, 1, 2};
        int num = getSingleNumber(arr);
        System.out.println("The number that appeared only once in the array: "+num);
    }

    public static int getSingleNumber(int[] arr) {
        if (arr == null || arr.length == 0) return -1; // Guard empty input
        int n = arr.length;

        //Brute-Force -> O(n2) : O(1)
        // for(int i=0; i<n; i++) {
        //     int count = 0;
        //     for(int j=0; j<n; j++) {
        //         if(arr[j] == arr[i]) count++;
        //     }
        //     if(count == 1) return arr[i];
        // }
        // return -1;

        // Optimal (Bitwise XOR) -> O(n) time : O(1) space
        // Why XOR? Because x ^ x = 0 (pairs cancel out) and x ^ 0 = x (order does not matter).
        int ans = 0;
        for (int num : arr) {
            ans ^= num; // Duplicate pairs cancel to 0; only the unique number survives
        }
        return ans;
    }
}
