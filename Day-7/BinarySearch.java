/**
 * BinarySearch
 */
public class BinarySearch {
    public static void main(String[] args) {
        int arr[] = {-1, 0, 3, 5, 9, 12};
        int target = 9;
        int index = binarySearch(arr, target);
        System.out.println("The index at which the target is found: "+index);
    }

    public static int binarySearch(int[] arr, int target) {
        int n = arr.length;

        //Brute force -> O(n) : O(1)
        // for(int i=0;i<n;i++) {
        //     if(arr[i] == target) return i;
        // }
        // return -1;

        // Optimal : binary search -> O(log n) : O(1)
        int low = 0;
        int high = n-1;
        while(low <= high) {
            int mid = low+(high - low)/2;

            if(arr[mid] == target) return mid;
            else if(arr[mid] < target) low = mid+1;
            else high = mid-1;
        }
        return -1;
    }


}