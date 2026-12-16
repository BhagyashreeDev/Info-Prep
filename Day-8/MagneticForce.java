import java.util.Arrays;

public class MagneticForce {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 7};
        int m = 3;
        int biggestGap = calculate(arr, m);
        System.out.println("The biggest gap between the 2 balls is: "+biggestGap);
    }

    public static int calculate(int[] arr, int noOfBalls) {
        int n = arr.length;

        Arrays.sort(arr);

        int low = 1;
        int high = arr[n-1] - arr[0];
        int ans = 1;

        while(low <= high) {
            int mid = (low + (high -low)/2);

            if(canPlace(arr, noOfBalls, mid)) {
                ans = mid;
                low = mid+1;
            } else {
                high = mid-1;
            }
        }
        return ans;
    }

    private static boolean canPlace(int[] arr, int m, int minDist) {
        int balls = 1;
        int lastPos = arr[0];

        for(int i=1; i<arr.length; i++) {
            if(arr[i]-lastPos >= minDist) {
                balls++;
                lastPos = arr[i];

                if(balls == m) return true;
            }
        }
        return false;
    }
}
