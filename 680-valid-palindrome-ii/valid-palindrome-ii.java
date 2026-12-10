class Solution {
    static boolean pal(String s,int i,int j)
    {
        while(i<j)
        {
            if(s.charAt(i)==s.charAt(j))
            {
            i++;
            j--;
            }
            else {return false;}
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int i=0;
        int count=0;
        int j=s.length()-1;
         pal( s, i, j);
        while(i<j)
        {
            if(s.charAt(i)==s.charAt(j))
            {  
            i++;j--;
            }
            else if (s.charAt(i)!=s.charAt(j))
            {
                 return pal(s,i+1,j) || pal(s,i,j-1);
                
                
            }
        }
        return true;

    }
}