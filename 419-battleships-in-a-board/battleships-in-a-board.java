class Solution {
     void find(char[][] grid , int i , int j )
    {
        if(i<0 || j<0 || i>=grid.length || j>= grid[0].length) return ;
        if(grid[i][j]=='.') return ;
        grid[i][j]='.';
        find(grid, i+1 ,j);
        find(grid, i-1,j);
        find(grid, i,j+1);
        find(grid ,i , j-1);
    }
    public int countBattleships(char[][] grid) {
        int count=0;
        for(int i =0 ;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length ;j++)
            {
                if(grid[i][j]=='X')
                {
                 find(grid , i,j );
                 count++;
                }                    
            }
        }
        return count;
    }
}