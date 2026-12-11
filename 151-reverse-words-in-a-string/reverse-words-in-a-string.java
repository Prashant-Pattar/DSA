class Solution {
    public String reverseWords(String s) {
        if(s==null || s.length()==0) return "";

        String trimmed = s.trim();
        if(trimmed.isEmpty()) return "";
        List<String> words=Arrays.asList(trimmed.split("\\s+"));
        Collections.reverse(words);

        return String.join(" ", words);

    }
}