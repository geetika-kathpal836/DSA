class Solution {
    public int cherryPickup(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][][] dp=new int[n][m][m];
        for(int i=0;i<n;i++){
            for(int j1=0;j1<m;j1++){
                Arrays.fill(dp[i][j1],-1);
            }
        }
        return solve(grid,dp,0,0,m-1,n,m);
    }
    public int solve(int[][] grid, int[][][] dp, int i, int j1, int j2,int n, int m){
        if(j1<0 || j1>=m || j2<0 || j2>=m) return -100000000;
        if(i==n-1){
            if(j1==j2) return grid[i][j1];
            else return grid[i][j1]+grid[i][j2];
        }
        if(dp[i][j1][j2]!=-1) return dp[i][j1][j2];
        int maxi=0;
        for(int dj1=-1;dj1<=1;dj1++){
            for(int dj2=-1;dj2<=1;dj2++){
                if(j1==j2)maxi=Math.max(maxi,grid[i][j1]+solve(grid,dp,i+1,j1+dj1,j2+dj2,n,m));
                else maxi=Math.max(maxi,grid[i][j1]+grid[i][j2]+solve(grid,dp,i+1,j1+dj1,j2+dj2,n,m));
            }
        }
        return dp[i][j1][j2]=maxi;
    }
}