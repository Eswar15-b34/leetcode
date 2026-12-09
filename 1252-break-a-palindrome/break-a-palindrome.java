class Solution {
    public String breakPalindrome(String p) {
        char [] pa = p.toCharArray();
        boolean b = true;
        int l = p.length()/2;
        if(l==0) return "";
        for(int i=0 ;i<l;i++)
        {
            if(pa[i]!='a')
            {
             pa[i]='a';
             b =false;
             break;
            }
        }
         if(b==false) return new String(pa);
        for(int j=p.length()-1; j>=l;j--)
        {
            if(pa[j]=='a')
            {
                pa[j]='b';
            }
            return new String(pa);
        }
      return "";
        
    }
}