class FindPivot {
    public static void main(String[] args) {

        int[] arr = new int[] {1,7,3,6,5,6}; // {1,2,3}  {2,1,-1}

        int pivot = getPivotIndex(arr);
        System.out.println("The pivot index where leftSum = rightSum is: "+pivot);
    }

    public static int getPivotIndex(int[] arr) {
        int n = arr.length;

        // Brute-Force -> O(n2) : O(1)
        // for(int i=0; i<n; i++) {
        //     int leftSum = 0;
        //     int rightSum = 0;

        //     for (int p=0; p<i; p++) {
        //         leftSum += arr[p];
        //     }

        //     for (int q=i+1; q<n; q++) {
        //         rightSum += arr[q];
        //     }

        //     if (leftSum == rightSum) return i;
        // }
        // return -1;

        // Optimal approach (Prefix Sum) -> O(n) time : O(1) space
        // Idea: At index i, left + arr[i] + right = totalSum => right = totalSum - left - arr[i]
        if (n == 0) return -1;

        int totalSum = 0;
        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;
        for (int i = 0; i < n; i++) {
            int rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum) return i;

            leftSum += arr[i]; // Update AFTER checking so arr[i] is excluded from both sides
        }
        return -1;


    }
}