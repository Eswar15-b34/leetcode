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
            pa[p.length()-1]='b';
            return new String(pa);

        
    }
}