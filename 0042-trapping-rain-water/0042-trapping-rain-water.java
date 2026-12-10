class Solution {
    public int trap(int[] nums) {
        int[] leftMax = new int[nums.length];
        int[] rightMax = new int[nums.length];

        int localMax = 0;
        int waterCap = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] > localMax){
                localMax = nums[i];
                leftMax[i] = localMax;
            }else{
                leftMax[i] = localMax; 
            }
        }
        localMax = 0;

        for(int i = nums.length - 1; i >= 0; i--){
            if(nums[i] > localMax){
                localMax = nums[i];
                rightMax[i] = localMax;
            }else{
                rightMax[i] = localMax;
            }
        }

        for(int i = 0; i < nums.length; i++){
            if((Math.min(leftMax[i], rightMax[i]) - nums[i]) > 0){
                waterCap += Math.min(leftMax[i], rightMax[i]) - nums[i];
            }
        }
    return waterCap;
    }
}