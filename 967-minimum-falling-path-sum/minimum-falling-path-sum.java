class Solution {
    int dp [][];
    int fin(int r , int c , int[][] arr )
    {
        if( c>=arr[0].length  ||c<0) return Integer.MAX_VALUE;
        if(r==arr.length-1) return arr[r][c];
        if(dp[r][c]!=Integer.MAX_VALUE) return dp[r][c];
        else
        {
        int l = fin(r+1,c-1,arr);
        int d = fin(r+1,c,arr);
        int rs = fin(r+1,c+1,arr);
        dp[r][c]=arr[r][c]+Math.min(l,Math.min(d,rs));
        return dp[r][c];
        }
    }
    public int minFallingPathSum(int[][] arr ) {
        int m=Integer.MAX_VALUE;
        int j=0 ;
        dp = new int[arr.length][arr[0].length];
        for(int [] i : dp)
        {
            Arrays.fill(i,Integer.MAX_VALUE);
        }
        for(int i=0 ;i<arr[0].length ;i++)
        {
            int k=fin(j,i,arr);
            m = Math.min(k,m);
        }
        return m;
    }
}