class Solution {
    public int removeDuplicates(int[] nums) {
        // Arrays of length 0, 1, or 2 are already valid
        if (nums.length <= 2) {
            return nums.length;
        }

        // y tracks the next write position (first 2 elements are always kept)
        int y = 2;

        // x scans ahead from index 2 to the end
        for (int x = 2; x < nums.length; x++) {
            // Only write nums[x] if it hasn't already appeared twice in the valid zone
            if (nums[x] != nums[y - 2]) {
                nums[y] = nums[x];
                y++;
            }
        }

        // y is the exact count of valid elements
        return y;
    }
}