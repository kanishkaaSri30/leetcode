import java.util.HashMap;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        HashMap<String, Integer> map = new HashMap<>();

        // Count the frequency of each string
        for (int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        // Find the kth string with a frequency of 1
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (map.get(arr[i]) == 1) {
                count++;
                if (count == k) {
                    return arr[i];
                }
            }
        }

        return "";
    }
}