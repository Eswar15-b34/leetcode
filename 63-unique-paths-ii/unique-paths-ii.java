class Solution {
    int memo[][];
    int unique(int g[][],int m, int n , int k , int l )
    {
        if( k>=m || l>=n) return 0;
        if(k==m-1 && l==n-1 ) return 1;
        if(g[k][l]==1 ) return 0;
        if(memo[k][l]!=-1) return memo[k][l];
         return memo[k][l] = unique(g,m,n,k+1,l)+unique(g,m,n,k,l+1);
    }
    public int uniquePathsWithObstacles(int[][] g) {
        int m = g.length;
        int n = g[0].length;
        if(g[m-1][n-1]==1 ) return 0;
        memo = new int[m+1][n+1];
        for(int i =0 ;i<memo.length;i++)
        {
            Arrays.fill(memo[i],-1);
        }
        return unique(g,m,n,0,0);

    }
}