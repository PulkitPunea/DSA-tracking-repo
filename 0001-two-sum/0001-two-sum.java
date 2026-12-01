class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int x = 0, y = 0;
        
        for(int i = 0; i < numbers.length; i++){
            if(!map.containsKey(target-numbers[i])){
                map.put(numbers[i], i);
                continue;
            }
            x = i;
            y = map.get(target - numbers[i]);
        }
        return new int[] {y, x}; 
    }
}