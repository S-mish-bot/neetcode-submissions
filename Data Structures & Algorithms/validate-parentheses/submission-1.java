class Solution {
    public boolean isValid(String s) {
        Stack<Character> parantheses = new Stack<>();
        HashMap<Character, Character> map = new HashMap<>();

        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '[');

        for (char c : s.toCharArray()) {
            if (map.containsKey(c)) {
                if (!parantheses.isEmpty() && parantheses.peek() == map.get(c)) {
                    parantheses.pop();
                } else return false;
            } else parantheses.push(c);
        }
        return parantheses.isEmpty();
        
    }
}
