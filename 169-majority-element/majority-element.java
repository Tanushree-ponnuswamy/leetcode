
import java.util.HashMap;

class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int max = 0;
        int ans = 0;

        // Count frequency
        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Find maximum frequency
        for(Integer key : map.keySet()) {

            if(map.get(key) > max) {
                max = map.get(key);
                ans = key;
            }
        }

        return ans;
    }
}
