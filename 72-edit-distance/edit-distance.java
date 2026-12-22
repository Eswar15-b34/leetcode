class Solution {
    int ans =Integer.MAX_VALUE;
    int [][] dp;
    int  find( String s1,String s2,int i,int j){
        if(i>=s1.length()){
            return s2.length()-j;
        }
        if(j>=s2.length()){
             return s1.length()-i;
        }
        if(dp[i][j]!=-1) return dp[i][j];
        if(s1.charAt(i)==s2.charAt(j)){
            dp[i][j] =find(s1,s2,i+1,j+1);
        }
        else{
            int l =1+find(s1,s2,i+1,j);
            int r =1+ find(s1,s2,i,j+1);
            int s = 1+find(s1,s2,i+1,j+1);
            dp[i][j]=Math.min(l,Math.min(r,s));
        }
        return dp[i][j];

    }
    public int minDistance(String s1, String s2) {
        dp = new int[s1.length()][s2.length()];
        for(int [] r : dp)
        {
            Arrays.fill(r,-1);
        }
        return find(s1,s2,0,0);
    }
}