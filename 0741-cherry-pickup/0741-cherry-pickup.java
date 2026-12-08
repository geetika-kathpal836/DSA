class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length;

        int[][][] dp = new int[n][n][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                Arrays.fill(dp[i][j], -100000000);
            }
        }

        dp[n-1][n-1][n-1] = grid[n-1][n-1];

        for(int i1 = n-1; i1 >= 0; i1--) {
            for(int j1 = n-1; j1 >= 0; j1--) {
                for(int i2 = n-1; i2 >= 0; i2--) {

                    int j2 = i1 + j1 - i2;

                    if(j2 < 0 || j2 >= n)
                        continue;

                    if(grid[i1][j1] == -1 || grid[i2][j2] == -1)
                        continue;

                    if(i1 == n-1 && j1 == n-1)
                        continue;

                    int cherries;

                    if(i1 == i2 && j1 == j2)
                        cherries = grid[i1][j1];
                    else
                        cherries = grid[i1][j1] + grid[i2][j2];

                    int downDown = -100000000;
                    int downRight = -100000000;
                    int rightDown = -100000000;
                    int rightRight = -100000000;

                    if(i1+1 < n && i2+1 < n)
                        downDown = dp[i1+1][j1][i2+1];

                    if(i1+1 < n)
                        downRight = dp[i1+1][j1][i2];

                    if(i2+1 < n && j1+1<n)
                        rightDown = dp[i1][j1+1][i2+1];

                    if(j1+1 < n)
                        rightRight = dp[i1][j1+1][i2];

                    int maxi = Math.max(
                        Math.max(downDown, downRight),
                        Math.max(rightDown, rightRight)
                    );

                    if(maxi != -100000000)
                        dp[i1][j1][i2] = cherries + maxi;
                }
            }
        }

        return Math.max(0, dp[0][0][0]);
    }
}