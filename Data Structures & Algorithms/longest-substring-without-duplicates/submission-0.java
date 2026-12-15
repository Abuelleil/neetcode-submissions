class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] charIndex = new int[128];
        int left=0;
        int maxLen=0;
        for(int right=0; right<s.length();right++){
            left=Math.max(left, charIndex[s.charAt(right)]);
            charIndex[s.charAt(right)] = right+1;
            maxLen=Math.max(maxLen, right-left+1);
       }
       return maxLen;
    }
}
