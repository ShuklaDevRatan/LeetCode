import java.util.HashMap;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        // Step 1: Count frequency of every string
        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        // Step 2: Find kth distinct string in original order
        for (String str : arr) {
            if (map.get(str) == 1) {
                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
}