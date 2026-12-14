class Solution {
    int n, m;
    public int countPyramids(int[][] grid) {
        n=grid.length;
        m=grid[0].length;
        int dpDown[][]=new int[n+1][m+1];
        int dpUp[][]=new int[n+1][m+1];
        for(int i=0; i<n;i++){
            Arrays.fill(dpDown[i],-1);
            Arrays.fill(dpUp[i],-1);
        }
        int total=0;
        for(int i=0; i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    int hDown=fertile(i,j,1,grid,dpDown);
                    total+=(hDown-1);

                    int hUp=fertile(i,j,-1,grid,dpUp);
                    total+=(hUp-1);
                }
            }
        }
        return total;
    }
    public int fertile(int i, int j, int dr, int [][] grid, int [][] dp){
        if(i<0 || j<0 || i>=n || j>=m || grid[i][j]==0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int left=fertile(i+dr,j-1,dr,grid,dp);
        int mid=fertile(i+dr,j,dr,grid,dp);
        int right=fertile(i+dr,j+1,dr,grid,dp);

        return dp[i][j]=1+Math.min(mid,Math.min(left,right));
    }
}