class Solution {
    public boolean isValid(String s) {
    Stack<Character> sc = new Stack();
    sc.push(s.charAt(0));
    Map<Character, Character> map = new HashMap<>();
    map.put(')', '(');
    map.put('}', '{');
    map.put(']', '[');
    // map.put('(', ')');
    // map.put('{', '}');
    // map.put('[' ,']');
        for(int i=1; i < s.length(); i++){
            if (!(sc.isEmpty()) && map.get(s.charAt(i)) == (sc.peek())) {
                sc.pop();
            }else{
                sc.push(s.charAt(i));
            }
        }
        return sc.isEmpty();
    }
}
