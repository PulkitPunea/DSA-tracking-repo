class Solution {
    public void moveZeroes(int[] nums) {
        if(nums.length <= 1){
            return;
        }

        int x = 0, y = 0;
        for(x = 0; x < nums.length; x++){
            if(nums[x] == 0 && nums[y] != 0){
                y = x;        
            }
            if(nums[y] == 0 && nums[x] != 0){
                nums[y] = nums[x];
                nums[x] = 0;
                y++;
            }
        }
    }
}