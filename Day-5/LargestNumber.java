import java.util.*;

/**
 * Problem: Largest Number (LeetCode #179)
 * Given a list of non-negative integers, arrange them such that they form
 * the largest possible number and return it as a String.
 *
 * Sample Input:  arr = [3, 30, 34, 5, 9]
 * Sample Output: "9534330"
 */
public class LargestNumber {
    public static void main(String[] args) {
        int[] arr = {3, 30, 34, 5, 9};

        String num = findTheLargestNumber(arr);
        System.out.println("The largest number possible is: "+num);
    }

    public static String findTheLargestNumber(int[] arr) {
        if (arr == null || arr.length == 0) return ""; // Guard empty input

        // Optimal (Custom Comparator Sort) -> O(n log n * k) time : O(n * k) space
        int n = arr.length;

        // Step 1: Convert ints to Strings so we can glue two numbers together and compare
        String[] strs = new String[n];
        for (int i = 0; i < n; i++) {
            strs[i] = String.valueOf(arr[i]);
        }

        // Step 2: Custom Sort — put 'a' before 'b' if (a + b) > (b + a)
        // Example: "3" + "30" = "330" > "303" = "30" + "3" -> "3" comes before "30".
        Arrays.sort(strs, (a, b) -> (b + a).compareTo(a + b));

        System.out.println(Arrays.toString(strs));

        // Step 3: Edge case — if the largest piece is "0", all pieces are "0" (e.g., [0, 0] -> "0")
        if (strs[0].equals("0")) {
            return "0";
        }

        // Step 4: Join strings using StringBuilder (avoids O(n^2) string concatenation)
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s);
        }
        return sb.toString();
    }
}
