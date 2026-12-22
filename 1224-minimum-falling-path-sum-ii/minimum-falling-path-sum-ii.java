class Solution {
    int dp[][];

    int fin(int r, int c, int[][] arr) {
        if (c >= arr[0].length || c < 0)
            return Integer.MAX_VALUE;
        if (r == arr.length - 1)
            return arr[r][c];
        if (dp[r][c] != Integer.MAX_VALUE)
            return dp[r][c];
        else {
            for (int i = 0; i < arr[0].length; i++) {
                if (i == c)
                    continue;
                int k = fin(r + 1, i, arr);
                if (k != Integer.MAX_VALUE)
                    dp[r][c] = Math.min(dp[r][c], arr[r][c] + k);
            }
            return dp[r][c];
        }
    }

    public int minFallingPathSum(int[][] arr) {
        int m = Integer.MAX_VALUE;
        int j = 0;
        dp = new int[arr.length][arr[0].length];
        for (int[] i : dp) {
            Arrays.fill(i, Integer.MAX_VALUE);
        }
        for (int i = 0; i < arr[0].length; i++) {
            int k = fin(j, i, arr);
            m = Math.min(k, m);
        }
        return m;
    }
}