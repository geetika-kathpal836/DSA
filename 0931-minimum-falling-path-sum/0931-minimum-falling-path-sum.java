class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int[][] dp=new int[n][n];
        for(int i=0;i<n;i++){
            dp[0][i]=matrix[0][i];
        }
        for(int i=1;i<n;i++){
            for(int j=0;j<n;j++){
                int straightup=matrix[i][j]+dp[i-1][j];
                int leftdiag=matrix[i][j];
                if(j-1<0){
                    leftdiag=Integer.MAX_VALUE;
                }else{
                    leftdiag+=dp[i-1][j-1];
                }
                int rightdiag=matrix[i][j];
                if(j+1>=n){
                    rightdiag=Integer.MAX_VALUE;
                }else{
                    rightdiag+=dp[i-1][j+1];
                }
                dp[i][j]=Math.min(straightup,Math.min(leftdiag,rightdiag));
            }
        }
        int mini=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            mini=Math.min(mini,dp[n-1][i]);
        }
        return mini;
    }
}