class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums==null || nums.length==0) return 0;

        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }

        int maxLength=0;
        int uniqueNumbers=set.size();

        for(int num:set){
            boolean hasPrevious = set.contains(num-1);
            if(!hasPrevious){
                int current=num;
                int currentLength=1;

                while(set.contains(current+1)){
                    current++;
                    currentLength++;
                }

                maxLength=Math.max(currentLength, maxLength);

                if(maxLength>uniqueNumbers/2){
                    break;
                }
            }
        }
        return maxLength;
    }
}