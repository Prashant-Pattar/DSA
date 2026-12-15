class Solution {
    public int findMaxLength(int[] nums) {
        if(nums==null || nums.length==0) return 0;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        int currentSum=0;
        int maxLength=0;

        for(int i=0;i<nums.length;i++){
            currentSum+=(nums[i]==0)?-1:1;

            if(map.containsKey(currentSum)){
                int length=i-map.get(currentSum);
                maxLength=Math.max(maxLength, length);
            }else{
                map.put(currentSum, i);
            }
        }
        return maxLength;
    }
}