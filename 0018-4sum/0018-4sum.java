class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> out = new ArrayList<>();
        int n = nums.length;
        if (n < 4) {
            return out;
        }

        Arrays.sort(nums);
        long longTarget = target;

        for (int i = 0; i < n - 3; i++) {
            // Skip duplicate values for the first anchor
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // Early pruning: smallest possible sum starting at i is already > target
            long minSumI = (long) nums[i] + nums[i + 1] + nums[i + 2] + nums[i + 3];
            if (minSumI > longTarget) {
                break;
            }

            // Early pruning: largest possible sum starting at i is still < target
            long maxSumI = (long) nums[i] + nums[n - 3] + nums[n - 2] + nums[n - 1];
            if (maxSumI < longTarget) {
                continue;
            }

            for (int j = i + 1; j < n - 2; j++) {
                // Skip duplicate values for the second anchor
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                // Early pruning for fixed i and j
                long minSumIJ = (long) nums[i] + nums[j] + nums[j + 1] + nums[j + 2];
                if (minSumIJ > longTarget) {
                    break;
                }

                long maxSumIJ = (long) nums[i] + nums[j] + nums[n - 2] + nums[n - 1];
                if (maxSumIJ < longTarget) {
                    continue;
                }

                int left = j + 1;
                int right = n - 1;

                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];

                    if (sum == longTarget) {
                        out.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        left++;
                        right--;

                        // Skip duplicate values for left and right pointers
                        while (left < right && nums[left] == nums[left - 1]) {
                            left++;
                        }
                        while (left < right && nums[right] == nums[right + 1]) {
                            right--;
                        }
                    } else if (sum < longTarget) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }

        return out;
    }
}