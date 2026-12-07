import java.util.*;

/**
 * Problem: Group Anagrams (LeetCode #49)
 * Given an array of lowercase strings strs, group the anagrams together
 * and return them as a list of lists (in any order).
 *
 * Sample Input:  strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 * Sample Output: [["bat"], ["nat", "tan"], ["ate", "eat", "tea"]]
 */
class GroupingAnagrams {
    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};

        List<List<String>> group = groupAnagrams(strs);
        System.out.println("The grouped anagrams are: "+group.toString());
    }

    public static List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) return new ArrayList<>(); // Guard empty input
        int n = strs.length;

        // Brute-Force -> O(n^2 * k) time : O(n) extra space (excluding output)
        // Why O(n^2 * k)?
        //   - Outer loop runs n times (for each word).
        //   - Inner loop runs up to n times (comparing with remaining words).
        //   - Each isAnagram(s, t) call scans up to k characters (where k = max word length).
        //   - Total = n * n * k = O(n^2 * k).
        // boolean[] visited = new boolean[n];
        // List<List<String>> list = new ArrayList<>();
        // for(int i=0; i<n; i++) {
        //     if(visited[i]) continue;

        //     List<String> group = new ArrayList<>();
        //     group.add(strs[i]);
        //     visited[i] = true;

        //     for(int j=i+1; j<n; j++) {
        //         if(!visited[j] && isAnagram(strs[i], strs[j])){
        //             group.add(strs[j]);
        //             visited[j] = true;
        //         }
        //     } 
        //     list.add(group);
        // }
        // return list;


        // Optimal (Sorted Word as Shared Key) -> O(n * k log k) time : O(n * k) space
        // Why O(n * k log k)? For each of the n words, sorting its k letters takes O(k log k).
        HashMap<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            // Turn word into sorted letters so all anagrams get the exact same key (e.g., "tea" -> "aet")
            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);

            // Create a new bucket list the first time we see this sorted key
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(strs[i]); // Drop the original word into its matching group
        }

        return new ArrayList<>(map.values()); // Collect all groups from the map
    }

    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        int[] count = new int[26];
        for(int i=0; i<s.length(); i++) {
            count[s.charAt(i)-'a']++;
            count[t.charAt(i)-'a']--;
        }
        for(int c : count) {
            if(c != 0) return false;
        }
        return true;
    }
}