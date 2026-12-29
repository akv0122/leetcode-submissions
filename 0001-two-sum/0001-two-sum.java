class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>(); 

        for(int i =0; i < nums.length; i++){
            //compliment
            int compliment = target - nums[i]; 

            if( map.containsKey(compliment)){

                int firstIdx = i; 
                int secondIdx = map.get(compliment); 

                return new int[]{firstIdx, secondIdx}; 

            }

            map.put(nums[i], i); 
        }

        return new int[]{}; 
        
    }
}