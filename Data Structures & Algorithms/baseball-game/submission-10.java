class Solution {
    public int calPoints(String[] operations) {
        int sum=0;
        Stack<Integer> s = new Stack();
        for(int i=0; i< operations.length;i++){
            switch(operations[i]){
                case "D": sum+=s.peek()*2; s.push(s.peek()*2); break;
                case "C": int curr = s.pop(); sum-=curr;break;
                case "+":int first = s.pop(); int second= s.peek(); s.push(first); s.push(first+second); sum+=(first+second); break;
                default:sum+=Integer.parseInt(operations[i]); s.push(Integer.parseInt(operations[i])); break; 
            }
        }
        return sum;
    }
}