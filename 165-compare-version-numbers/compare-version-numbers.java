class Solution {
    public int compareVersion(String version1, String version2) {
       int i = 0;
       int j= 0;
       while(i<=version1.length()-1 || j<=version2.length()-1)
       {
        String s = "";
        String s1= "";
         while(i<version1.length() && (version1.charAt(i))!=('.') )
         {

            s=s+version1.charAt(i);
            i++;
         }
         while(j<version2.length() && (version2.charAt(j))!=('.'))
         {

            s1=s1+version2.charAt(j);
            j++;
         }
         int k=0 ;
         int l=0 ;
         if(s.length()!=0)
          k = Integer.valueOf(s);
         if(s1.length()!=0)
          l = Integer.valueOf(s1);
         if(k>l) return 1;
         else if(k<l) return -1;
         else
         i++;
         j++;
       }
       return 0;
    }
}