class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Stores each visited number and its index: <number, index>
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // Check if the required complement has already been seen
            Integer complementIndex = seen.get(complement);
            if (complementIndex != null) {
                // Return immediately once the valid pair is found
                return new int[] { complementIndex, i };
            }

            // Record the current number and its index for future lookups
            seen.put(nums[i], i);
        }

        // Fallback (problem guarantees exactly one solution)
        return new int[] {};
    }
}