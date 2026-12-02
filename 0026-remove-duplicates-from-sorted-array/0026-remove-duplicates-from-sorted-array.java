class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        // y tracks the position of the last confirmed unique element
        int y = 0;

        // x scans ahead for the next distinct value
        for (int x = 1; x < nums.length; x++) {
            if (nums[x] != nums[y]) {
                y++;
                nums[y] = nums[x];
            }
        }

        // Since y is 0-indexed, the total count of unique elements is y + 1
        return y + 1;
    }
}