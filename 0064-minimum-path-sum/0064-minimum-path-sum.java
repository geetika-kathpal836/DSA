class Solution {
    public int minPathSum(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] dp=new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(grid,dp,n-1,m-1);
    }
    public int solve(int[][] grid, int[][] dp, int i, int j){
        if(i==0 && j==0){
            return grid[0][0];
        }
        if(i<0 || j<0) return Integer.MAX_VALUE;
        if(dp[i][j]!=-1) return dp[i][j];
        int up=grid[i][j];
        if(solve(grid,dp,i-1,j)==Integer.MAX_VALUE){
            up=Integer.MAX_VALUE;
        }else{
            up+=solve(grid,dp,i-1,j);
        }
        int left=grid[i][j];
        if(solve(grid,dp,i,j-1)==Integer.MAX_VALUE){
            left=Integer.MAX_VALUE;
        }else{
            left+=solve(grid,dp,i,j-1);
        }
        if(up==Integer.MAX_VALUE){
            return dp[i][j]=left;
        }
        if(left==Integer.MAX_VALUE){
            return dp[i][j]=up;
        }
        return dp[i][j]=Math.min(up,left);
    }
}