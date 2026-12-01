import java.util.HashMap;

public class MajorityElement {
    public static void main(String[] args) {
        int arr[] = new int[] {1, 1, 2, 2, 2, 2, 1};
        
        int majorityElement = getMajorityElement(arr);

        System.out.println("The Majority element is: "+majorityElement);
        
    }

    static int getMajorityElement(int[] arr) {
        int n = arr.length;
        if (n == 0) return -1;


        // Using HashMap to store {element, occurences} -> O(n) : O(n)
        // HashMap<Integer, Integer> map = new HashMap<>();
        // for(int i: arr) {
        //     map.put(i, map.getOrDefault(i, 0)+1);
        //     if (map.getOrDefault(i, 0) > n/2) {
        //         return i;
        //     }
        // }
        // return -1;

        // using Morres voting algo -> O(n) : O(1)
        int vote = 0;
        int candidate = 0;
        for (int i:arr) {
            if(vote==0) candidate=i;

            if(candidate==i) vote++;
            else vote--;
        }

        int count=0;
        for(int i:arr) {
            if(i==candidate) count++;
        }

        return count > n/2 ? candidate : -1;
    }
}
