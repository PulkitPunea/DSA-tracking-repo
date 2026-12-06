class Solution {
    public int[] sortedSquares(int[] nums) {
        //Squaring every element of array
        for(int i = 0; i < nums.length; i++){
            nums[i] *= nums[i];
        }
        
        int x = 0, y = nums.length - 1;
        int[] out = new int[nums.length];

        for(int i = nums.length-1; i >= 0; i--){
            if(nums[x] > nums[y]){
                out[i] = nums[x];
                x++;
            }else{
                out[i] = nums[y];
                y--;
            }
        }
        return out;




    }
}