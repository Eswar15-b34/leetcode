class Solution {
    int dp [][];
    int fun(int [][] grid , int i , int j )
    {
        if(i>=grid.length || j>=grid[0].length ) return Integer.MAX_VALUE;
        if(i==grid.length-1 && j==grid[0].length-1)  return grid[i][j];
        if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];
        int l = fun(grid , i+1 ,j);
        int r = fun(grid, i , j+1);
        return dp[i][j] = grid[i][j]+Math.min(l,r);

    }
    public int minPathSum(int[][] grid) {
        dp = new int[grid.length][grid[0].length];
        for(int [] r : dp)
        {
            Arrays.fill(r,Integer.MAX_VALUE);
        }
        return fun(grid,0,0);
    }
}