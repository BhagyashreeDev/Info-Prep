import java.util.Arrays;
import java.util.*;

class TwoSum{
    public static void main(String[] args) {
        int[] arr = new int[] {8,5,4,5};   // {2, 6, 8, 7}  // {8,11,10,7}
        int target = 9;

        int[] indexes = calculateTwoSum(arr, target);
        System.out.println("The indexes that result sum "+target+" are: "+Arrays.toString(indexes));
    }

    static int[] calculateTwoSum(int[] arr, int target) {
        int n = arr.length;
        if (n==0) return new int[]{-1, -1};

        // Brute-Force -> O(n2) : O(1)
        /** for (int i=0;i<n;i++) {
            for(int j=i+1;j<n;j++) {
                if (arr[i]+arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1}; */

        // Using HashMap to store {element, index} -> O(n) : O(n)
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<n;i++) {
            int complement = target - arr[i];

            if(map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(arr[i], i);
        }
        return new int[] {-1, -1};
    }
}