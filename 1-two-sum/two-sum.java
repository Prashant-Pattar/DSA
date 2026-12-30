class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> set = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int currNum= nums[i];
            int requiredNum = target - currNum;
            if(set.containsKey(requiredNum)){
                return new int[]{set.get(requiredNum), i};
            }
            set.putIfAbsent(currNum, i);
        }
        return new int[]{};
    }
}