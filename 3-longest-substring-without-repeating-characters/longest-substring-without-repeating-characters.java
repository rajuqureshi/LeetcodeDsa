class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int i=0,j=0,maxLen =0;
        Set<Character> set = new HashSet<>();
        while(i<s.length()){
            if(!set.contains(s.charAt(i))){
                set.add(s.charAt(i));
                int currLen = i-j+1;
                maxLen = Math.max(maxLen,currLen);
                i++;
            }else{
                set.remove(s.charAt(j));
                j++;
            }
        }
        return maxLen;
    }
}