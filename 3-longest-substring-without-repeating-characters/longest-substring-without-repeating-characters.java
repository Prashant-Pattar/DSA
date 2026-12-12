class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> window= new HashSet<>();
        int max=0;
        int left=0;

        for(int right=0;right<s.length();right++){
            char currentChar=s.charAt(right);
            while(window.contains(currentChar)){
                window.remove(s.charAt(left));
                left++;
            }

            window.add(currentChar);
            max=Math.max(max, right-left+1);
        }
        return max;
    }
}
