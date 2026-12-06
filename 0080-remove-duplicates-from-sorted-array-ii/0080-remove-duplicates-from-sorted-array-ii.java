class Solution {
    public int removeDuplicates(int[] nums) {
        // Arrays of length 0, 1, or 2 are already valid
        if (nums.length <= 2) {
            return nums.length;
        }
        
        int y = 2;
        
        for (int x = 2; x < nums.length; x++) {
            if(nums[x] != nums[y-2]){
                nums[y] = nums[x];
                y++;
            }
        }
        return y;
    }
}