class Solution {
    public boolean checkClose(int a, int b, int x){
        return (Math.abs(a-x) < Math.abs(b-x) || ((Math.abs(a-x) == Math.abs(b-x)) && a < b  ));
    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> result = new ArrayList<>();
        int left=0;
        int right= arr.length-k;
        while(left < right){
            int mid = left + (right - left) / 2;
            
            if(checkClose(arr[mid], arr[mid+k],x)){ //left is closer 
                right = mid;
            }else{// right is closer
                left = mid+1;
            }
        }
        for(int i = left; i < left + k; i++){
            result.add(arr[i]);
        }
        return result;
    }
}