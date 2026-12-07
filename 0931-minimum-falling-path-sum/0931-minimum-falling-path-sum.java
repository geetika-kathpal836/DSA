class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int[] prev=new int[n];
        for(int i=0;i<n;i++){
            prev[i]=matrix[0][i];
        }
        for(int i=1;i<n;i++){
            int[] curr=new int[n];
            for(int j=0;j<n;j++){
                int straightup=matrix[i][j]+prev[j];
                int leftdiag=matrix[i][j];
                if(j-1<0){
                    leftdiag=Integer.MAX_VALUE;
                }else{
                    leftdiag+=prev[j-1];
                }
                int rightdiag=matrix[i][j];
                if(j+1>=n){
                    rightdiag=Integer.MAX_VALUE;
                }else{
                    rightdiag+=prev[j+1];
                }
                curr[j]=Math.min(straightup,Math.min(leftdiag,rightdiag));
            }
            prev=curr;
        }
        int mini=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            mini=Math.min(mini,prev[i]);
        }
        return mini;
    }
}