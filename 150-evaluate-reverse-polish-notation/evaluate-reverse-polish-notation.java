class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        int ans = 0;
        for(int i =0 ;i<tokens.length ;i++)
        {
            if(tokens[i].equals("+"))
            {
                int temp = st.pop();
                int temp2 = st.pop();
                st.push(temp+temp2);
            }
            else if(tokens[i].equals("*"))
            {
                int temp = st.pop();
                int temp2 = st.pop();
                st.push(temp*temp2);
            }
            else if(tokens[i].equals("/"))
            {
                int temp = st.pop();
                int temp2 = st.pop();
                st.push(temp2/temp);
            }
            else if(tokens[i].equals("-"))
            {
                int temp = st.pop();
                int temp2 = st.pop();
                st.push(temp2-temp);
            }
            else
            {
                st.push(Integer.valueOf(tokens[i]));
            }
        }
        return st.peek();
    }
}