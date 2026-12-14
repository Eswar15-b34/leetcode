class Solution {
    public String orderlyQueue(String s, int k) {
        if(k>1)
        {
            char [] arr = s.toCharArray();
            Arrays.sort(arr);
            return new String(arr);
        }
        else
        {
            String ans = s;
            String st = s+s;
            int i=1;
            while(i<s.length())
            {
            String sr = st.substring(i,i+s.length());
            int cmp = ans.compareTo(sr);
            if(cmp>0) ans=sr;
            i++;
            }
            return ans;
        }
    }
}