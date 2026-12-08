import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Maps each number to its index
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // Check if the required complement has already been visited
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }

            // Store the current number and its index
            seen.put(nums[i], i);
        }

        return new int[]{}; // Problem guarantees exactly one solution
    }
}
