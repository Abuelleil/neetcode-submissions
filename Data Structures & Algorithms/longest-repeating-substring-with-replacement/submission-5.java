class Solution {
    public int characterReplacement(String s, int k) {
        int[] counts = new int[26];
        int maxFreq = 0;
        int left=0;
        int longest=0;
        for(int right=0; right < s.length(); right++){
            int index = s.charAt(right) - 'A';
            counts[index]++;
            maxFreq = Math.max(maxFreq, counts[index]);
            if(right-left+1-maxFreq > k){
                counts[s.charAt(left) - 'A']--;
                left++;
            }
            longest=Math.max(longest, right-left+1);
        }
        return longest;
    }
}
