class Solution {
    public int lengthOfLongestSubstring(String s) {
      HashSet<Character> hs = new HashSet<>();
      int j=0 ;
      int i =0 ;
      int m=0;
      while(i<s.length())
      {
          if(!hs.contains(s.charAt(i)))
          {
            hs.add(s.charAt(i));
              i++;
          }
          else
          {
            while(hs.contains(s.charAt(i)))
            {
               hs.remove(s.charAt(j));
               j++;
            }
          }
          m=Math.max(m,i-j);
      }
      return m;
    }
}