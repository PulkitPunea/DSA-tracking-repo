class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);

        // Initialize with the first valid triplet sum
        int closestSum = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {
            int x = i + 1;
            int y = nums.length - 1;

            while (x < y) {
                int sum = nums[i] + nums[x] + nums[y];

                // Update closestSum if the current sum is nearer to target
                if (Math.abs(sum - target) < Math.abs(closestSum - target)) {
                    closestSum = sum;
                }

                // Steer pointers based on how sum compares to target
                if (sum == target) {
                    return sum; // Exact match found; can't get closer than 0 distance
                } else if (sum < target) {
                    x++;
                } else {
                    y--;
                }
            }
        }

        return closestSum;
    }
}