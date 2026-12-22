class Solution {
    public int maxVowels(String s, int k) {
        String st = "aeiou";
        int c=0 ;
        int b =0 ;
        for(int i =0 ;i<s.length();i++)
        {
            if(st.contains(String.valueOf(s.charAt(i))))
            {
                c++;
            }
            if(i>=k)
            {
              if(st.contains(String.valueOf(s.charAt(i-k))))
              {
                c--;
              }
            }
            b = Math.max(b,c);
        }
        return b;
    }
}