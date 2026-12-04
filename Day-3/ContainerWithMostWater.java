public class ContainerWithMostWater {
    public static void main(String[] args) {
        int[] arr = new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int maxCapacity = findMaxCapacity(arr);
        System.out.println("The container with maximum water is of capacity: "+maxCapacity);
    }

    static int findMaxCapacity(int[] arr) {
        int n = arr.length;

        // Brute-Force -> O(n2) : O(1)
        // int maxCapacity = 0;
        // for(int i=0; i<n; i++) {
        //     for(int j=i+1; j<n; j++) {
        //         int water = (j-i) * (Math.min(arr[i], arr[j]));
        //         maxCapacity = Math.max(maxCapacity, water);
        //     }
        // }
        // return maxCapacity;

        // Optimal - Two Pointer -> O(n) : O(1)
        int left = 0;
        int right = n-1;
        int maxCapacity = 0;
        while(left < right) {
            int minH = Math.min(arr[left], arr[right]);
            int water = (right - left) * minH;
            maxCapacity = Math.max(maxCapacity, water);

            while(left < right && arr[left] <= minH) left++;
            while(left < right && arr[right] <= minH) right--;
        }
        return maxCapacity;
    }
}
