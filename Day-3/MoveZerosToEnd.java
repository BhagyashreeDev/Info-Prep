import java.util.Arrays;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12}; // {0}  // {4, 5, 0, 0, 1}

        moveZerosToEnd(arr);
        System.out.println("The array after moving all zeroes to the end is: "+Arrays.toString(arr));
    }

    static void moveZerosToEnd(int[] arr) {
        int n = arr.length;

        // Brute-Force -> O(n) : O(n)
        // int[] temp = new int[n];
        // int j = 0;
        // for(int i : arr) {
        //     if(i != 0) {
        //         temp[j] = i;
        //         j++;
        //     }
        // }

        // for(int i=0; i<n; i++) {
        //     arr[i] = temp[i];
        // }

        // Optimal - Approach -> O(n) : O(1)
        int slow = 0;
        for(int fast = 0; fast<n; fast++) {
            if(arr[fast] != 0) {
                int temp = arr[slow];
                arr[slow] = arr[fast];
                arr[fast] = temp;
                slow++;
            }
        }
    }
}
