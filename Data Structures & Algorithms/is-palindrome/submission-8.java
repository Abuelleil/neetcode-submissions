class Solution {
    public boolean isPalindrome(String s) {
        char [] arr = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase().toCharArray();
        int l = 0;
        int r = arr.length-1;
        while(l < r){
            if(arr[l]!=arr[r]) return false;
            else{
                l++;
                r--;
            }
        }
        return true;
    }
}
