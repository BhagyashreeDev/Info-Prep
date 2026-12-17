
/**
   * Search in RotatedSortedArray
   */
  public class SearchinRotatedSortedArray {
    public static void main(String[] args) {
      int[] arr = {4, 5, 6, 7, 0, 1, 2};
      int target = 0;

      int index = search(arr, target);
      System.out.println("The index at which we get the target is in the sorted rotated array: "+index);
    }

    public static int search(int[] arr, int target) {
      int n = arr.length;


      //Brute-Force -> O(n) : O(1)
      // for (int i = 0; i < arr.length; i++) {
      //       if (arr[i] == target) return i;
      //   }
      //   return -1;


      //Binary Search -> O(log n) : O(1)
      int low = 0;
      int high = n-1;

      while(low <= high) {
        int mid = (low + (high-low)/2);

        if(arr[mid] == target) return mid;

        if(arr[low] <= arr[mid]) {
          if(arr[low] <= target && target < arr[mid]) {
            high = mid-1;
          } else {
            low = mid+1;
          }
        } else {
          if(arr[mid] < target && target <= arr[high]) {
            low = mid+1;
          } else {
            high = mid-1;
          }
        }

      }
      return -1;
    }
    
  }