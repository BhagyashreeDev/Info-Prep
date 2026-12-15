import java.util.Arrays;

public class FirstandLastPositioninSortedArray {
    public static void main(String[] args) {
        int arr[] = {5, 7, 7, 8, 8, 8}; 
        int target = 8;
        int[] indexes = find(arr, target);
        System.out.println("The indexes where the target is started and ended is : "+Arrays.toString(indexes));
    }

    public static int[] find(int[] arr, int target) {

        //Brute force -> O(n) : O(1)
        // int first = -1;
        // int last = -1;
        // for(int i=0; i<arr.length; i++) {
        //     if(arr[i] == target) {
        //         if(first == -1) first = i;
        //         else last = i;
        //     }
        // }
        // return new int[] {first, last};


        // Optimal -> O(log n) : O(1)
        int first = postionInArray(arr, target, true);
        if(first == -1) return new int[] {-1, -1};
        int last = postionInArray(arr, target, false);
        return new int[] {first, last};
    }

    public static int postionInArray(int[] arr, int target, boolean isFirst) {
        int low = 0;
        int high = arr.length-1;
        int ans = -1;

        while(low <= high) {
            int mid = low+(high-low)/2;

            if(arr[mid] == target) {
                ans = mid;
                if(isFirst) high = mid-1;
                else low = mid+1;
            } else if(arr[mid] < target) {
                low = mid+1;
            } else {
                high = mid-1;
            }
        }
        return ans;
    }
}
