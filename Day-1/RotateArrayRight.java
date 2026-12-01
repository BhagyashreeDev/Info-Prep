import java.util.*;

public class RotateArrayRight {

    public static void swap(int[] nums, int left, int right) {
        while(left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    public static void rotateRight(int[] nums, int k) {
        int n = nums.length;
        if (n <= 1) return;
        k = k % n;
        if (k == 0) return;
        swap(nums, 0, n-1);
        swap(nums, 0, k-1);
        swap(nums, k, n-1);
    }
    
    public static int solve(int[] nums, int k) {
        rotateRight(nums, k);
        // TODO: count frequencies with HashMap and return max freq (smallest on tie)

        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        int value = -1;
        for(int i : nums) {
            map.put(i, map.getOrDefault(i, 0)+1);

            if (count < map.get(i)) {
                value = i;
                count = map.get(i);
            } else if (count == map.get(i) && value > i) {
                value = i;
            }

        }

        return value;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 3, 2, 3, 4, 1, 3};
        System.out.println("Test 1 Ans: " + solve(a1, 2) + " | Rotated: " + Arrays.toString(a1));
        // Expected Ans: 3 | Rotated: [1, 3, 1, 3, 2, 3, 4]

        int[] a2 = {-5, 2, -5, 2, 10};
        System.out.println("Test 2 Ans: " + solve(a2, 1) + " | Rotated: " + Arrays.toString(a2));
        // Expected Ans: -5 | Rotated: [10, -5, 2, -5, 2]

        int[] a3 = {10, 20, 30};
        System.out.println("Test 3 Ans: " + solve(a3, 1_000_000_001) + " | Rotated: " + Arrays.toString(a3));
        // Expected Ans: 10 | Rotated: [20, 30, 10]

        int[] a4 = {42};
        System.out.println("Test 4 Ans: " + solve(a4, 5) + " | Rotated: " + Arrays.toString(a4));
        // Expected Ans: 42 | Rotated: [42]
    }
} 
