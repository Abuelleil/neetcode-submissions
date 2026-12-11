class Solution {
    public boolean isValid(String s) {
    Stack<Character> sc = new Stack();
    Map<Character, Character> map = new HashMap<>();
    map.put(')', '(');
    map.put('}', '{');
    map.put(']', '[');
    // map.put('(', ')');
    // map.put('{', '}');
    // map.put('[' ,']');
        for(int i=0; i < s.length(); i++){
            if (!(sc.isEmpty()) && map.get(s.charAt(i)) == (sc.peek())) {
                sc.pop();
            }else{
                sc.push(s.charAt(i));
            }
        }
        return sc.isEmpty();
    }
}
