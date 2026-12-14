class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int l = n-1;
        int r = m-1;
        int lastnum = n+m-1;
        while(lastnum >= 0){
            if(r < 0) {  
                nums1[lastnum] = nums2[l];
                l--;
            } else if(l < 0) {  
                nums1[lastnum] = nums1[r]; r--;
            }
            else if(nums2[l] > nums1[r]){
                nums1[lastnum] = nums2[l];
                l--;
            }else{
                nums1[lastnum] = nums1[r];
                r--;
            }
            lastnum--;
        }
        
    }
}