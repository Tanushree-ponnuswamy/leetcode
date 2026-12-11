
import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        // Store first array elements
        for (int i = 0; i < nums1.length; i++) {
            set.add(nums1[i]);
        }

        // Check second array
        for (int i = 0; i < nums2.length; i++) {

            if (set.contains(nums2[i])) {
                result.add(nums2[i]);
            }
        }

        // Convert HashSet into array
        int[] ans = new int[result.size()];

        int i = 0;

        for (int num : result) {
            ans[i++] = num;
        }

        return ans;
    }
}
