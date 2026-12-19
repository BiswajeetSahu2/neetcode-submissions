class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int total = 0;
        for(int i = 0; i < operations.length; i++){
            if(operations[i].equals("C")){
                st.pop();
            } else if(operations[i].equals("D")){
                st.push(2*st.peek());
            } else if(operations[i].equals("+")){
                int last = st.get(st.size() - 1);
                int secondLast = st.get(st.size() - 2);
                st.push(last+secondLast);
            } else {
                int n = Integer.parseInt(operations[i]);
                st.push(n);
            }
        }
        while(!st.isEmpty()){
            total += st.pop();
        }
        return total;
    }
}