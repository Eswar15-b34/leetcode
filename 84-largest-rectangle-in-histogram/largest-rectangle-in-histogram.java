class Solution {
    int []  nse(int [] h )
    {
        int [] arr = new int[h.length];
        Stack<Integer> st = new Stack();
        for(int i = arr.length-1 ;i>=0 ;i--)
        {
            while(!st.isEmpty() && h[st.peek()]>=h[i])
            {
                st.pop();
            }
            if(st.isEmpty()) 
            {
                arr[i]= arr.length ;
            }
            else
            {
                arr[i]=st.peek();
            }
            st.push(i);
        }
        return arr;
    }
    int [] pse(int [] h)
    {
        int [] arr = new int[h.length];
        Stack<Integer> st = new Stack();
        for(int i = 0 ;i<arr.length ;i++)
        {
            while(!st.isEmpty() && h[st.peek()]>=h[i])
            {
                st.pop();
            }
            if(st.isEmpty()) 
            {
                arr[i]= -1 ;
            }
            else
            {
                arr[i]=st.peek();
            }
            st.push(i);
        }
        return arr;
    }
    public int largestRectangleArea(int[] h) {
        int [] r = nse(h);
        int [] l = pse(h);
        int max =Integer.MIN_VALUE;
        for(int i =0 ; i<h.length ;i++)
        {
            int k = r[i]-l[i]-1;
            int p = k*h[i];
            max=Math.max(p,max);
        }
        return max;
    }
}