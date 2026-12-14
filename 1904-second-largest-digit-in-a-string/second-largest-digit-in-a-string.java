class Solution {
    public int secondHighest(String s) {
        if(s==null || s.length()<2) return -1;

        char[] arr=s.toCharArray();
        int largest=-1;
        int secondLargest=-1;

        for(char c:arr){
            if(Character.isDigit(c)){
                int num=c-'0';

                if(num>largest){
                    secondLargest=largest;
                    largest=num;
                }else if(num>secondLargest && num!=largest){
                    secondLargest=num;
                }
            }
        }
        return secondLargest;
    }
}