class CapacityToShipPackagesWithinDDays {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int days = 5;

        int minShipCap = calculate(arr, days);
        System.out.println("The minimum capacity that can be considered is: "+minShipCap);
    }

    public static int calculate(int[] arr, int days) {
        int n = arr.length;

        int maxCap = 0;
        int totalCap = 0;
        for(int i : arr) {
            maxCap = Math.max(maxCap, i);
            totalCap += i; 
        }

        //Brute-Force -> O(n * (sum - max)) : O(1)
        // for(int i=maxCap; i<= totalCap; i++) {
        //     if(canShip(arr, days, i)) return i;
        // }
        // return totalCap;

        //Binary Search -> O(n log(sum - max)) : O(1)
        int low = maxCap;
        int high = totalCap;

        int ans = high;
        while(low <= high) {
            int mid = (low + (high-low)/2);

            if(canShip(arr, days, mid)) {
                ans = mid;
                high = mid-1;
            } else {
                low = mid+1;
            }
        }
        return ans;
    }

    public static boolean canShip(int[] arr, int days, int capacity) {
        int daysCount = 1;
        int sum = 0;

        for(int i : arr) {
            if(sum+i > capacity) {
                daysCount++;
                sum = i;
            } else {
                sum += i;
            }
        }
        return daysCount <= days;
    }
} 