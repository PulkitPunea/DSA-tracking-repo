class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();
        if (nums.length < 3) {
            return out;
        }

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            // Since the array is sorted, if the smallest number is > 0, no triplet can sum to 0
            if (nums[i] > 0) {
                break;
            }

            // 1. Skip duplicate anchors
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int x = i + 1;
            int y = nums.length - 1;

            while (x < y) {
                int sum = nums[i] + nums[x] + nums[y];

                if (sum == 0) {
                    out.add(Arrays.asList(nums[i], nums[x], nums[y]));
                    x++;
                    y--;

                    // 2. Skip duplicate pairs for this anchor
                    while (x < y && nums[x] == nums[x - 1]) {
                        x++;
                    }
                    while (x < y && nums[y] == nums[y + 1]) {
                        y--;
                    }
                } else if (sum > 0) {
                    y--;
                } else {
                    x++;
                }
            }
        }

        return out;
    }
}