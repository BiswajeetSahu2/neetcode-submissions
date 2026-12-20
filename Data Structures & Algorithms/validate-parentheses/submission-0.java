class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        int n = s.length();
        int start = 0;

        while (start < n) {
            Character ch = s.charAt(start);
            if(ch == '(' || ch == '[' || ch == '{'){
                st.push(ch);
            } else {
                if(st.isEmpty()){
                    return false;
                }

                if(ch == ')' && st.peek() == '('
                || ch == '}' && st.peek() == '{'
                || ch == ']' && st.peek() == '['){
                    st.pop();
                } else {
                    return false;
                }
            }
            start++;            
        }
        return st.isEmpty();
    }
}
