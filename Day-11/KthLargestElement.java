import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Problem: Kth Largest Element in an Array (LeetCode #215)
 * Given an integer array arr and an integer k, return the kth largest
 * element in sorted order (counting duplicates, not distinct).
 *
 * Sample Input:  arr = [3, 2, 1, 5, 6, 4], k = 2
 * Sample Output: 5
 */
public class KthLargestElement {
    public static void main(String[] args) {
        int arr[] = {3, 2, 1, 5, 6, 4};
        int k = 2;

        int KthLargestElement = calculate(arr, k);
        System.out.println("The kth largest element in an array is: "+KthLargestElement);
    }

    public static int calculate(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) return -1; // Guard invalid k or empty input
        int n = arr.length;

        // Sorting Approach -> O(n log n) time : O(1) extra space
        // Arrays.sort(arr);
        // return arr[arr.length - k];

        // Min-Heap of Size K -> O(n log k) time : O(k) space
        // Java's PriorityQueue is a Min-Heap by default (smallest item sits on top).
        // Keep only the top k largest items by kicking out the smallest whenever size > k.
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i : arr) {
            pq.offer(i);

            if (pq.size() > k) {
                pq.poll(); // Remove smallest so only the k largest elements survive
            }
        }
        return pq.peek(); // Smallest among the top k largest = the exact kth largest!
    }
}
