import java.util.Arrays;

public class TwoSumSorted {
    public static void main(String[] args) {
        int[] arr = new int[] {2, 4, 6, 9, 14};
        int target = 13;

        int[] indexes = getIndexes(arr, target);
        System.out.println("The indexes where we get the sum = target is: " + Arrays.toString(indexes));
    }

    static int[] getIndexes(int[] arr, int target) {
        int n = arr.length;

        // Brute-Force -> O(n^2) time : O(1) space
        // for(int i=0; i<n; i++) {
        //     for(int j=i+1; j<n; j++) {
        //         if (arr[i] + arr[j] == target) {
        //             return new int[] {i+1, j+1};
        //         }

        //         if(arr[i] + arr[j] > target) {
        //             break;
        //         }
        //     }
        // }
        // return new int[] {-1, -1};

        // Optimal - Two Pointers (Opposite Ends) -> O(n) time : O(1) space
        // Because arr is sorted: sum > target => right-- (shrink sum); sum < target => left++ (grow sum).
        int left = 0;
        int right = n-1;
        while(left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) return new int[] {left+1, right+1};
            else if (sum > target) right--;
            else left++;
        }
        return new int[] {-1, -1};
    }
}
