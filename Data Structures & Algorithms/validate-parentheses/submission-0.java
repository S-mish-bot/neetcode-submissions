class Solution {
    public boolean isValid(String s) {
        System.out.println("The input string is:" + s);
        while (s.contains("()") || s.contains("{}") || s.contains("[]")) {
            s = s.replace("()", "");
            s = s.replace("{}", "");
            s = s.replace("[]", "");
            System.out.println("The new string is:" + s);
        }
        return s.isEmpty();
        
    }
}
