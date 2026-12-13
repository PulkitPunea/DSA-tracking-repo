class Solution {
    public double findMaxAverage(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) {
            return 0.0;
        }

        long runningSum = 0;
        for (int i = 0; i < k; i++) {
            runningSum += nums[i];
        }

        long maxSum = runningSum;
        for (int i = k; i < nums.length; i++) {
            runningSum += nums[i] - nums[i - k];
            if (runningSum > maxSum) {
                maxSum = runningSum;
            }
        }

        return (double) maxSum / k;
    }
}