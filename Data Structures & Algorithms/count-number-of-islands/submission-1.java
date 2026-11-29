class Solution {

    public void dfs(char[][]grid,boolean[][]vis,int row, int col,int m, int n)
    {
        vis[row][col] = true;
        int[]delr={-1,0,1,0};
        int[]delc={0,1,0,-1};
        for(int i=0;i<4;i++)
        {
            int nrow = row+delr[i];
            int ncol = col+delc[i];

            if(nrow>=0 && ncol >=0 && nrow<m && ncol<n && grid[nrow][ncol]=='1' && !vis[nrow][ncol])
            {
                dfs(grid,vis,nrow,ncol,m,n);
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][]vis = new boolean[m][n];
        int count =0;
        for(int i=0; i<m; i++)
        {
            for(int j=0;j<n;j++)
            {
                if(grid[i][j]=='1' && !vis[i][j])
                {
                    dfs(grid,vis,i,j,m,n);
                    count++;
                }
            }
        }
        return count;
    }
}
