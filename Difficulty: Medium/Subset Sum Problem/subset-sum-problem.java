class Solution {
    static boolean isSubsetSum(int arr[], int sum) {
        // code here
        int n=arr.length;
        int[][] dp=new int[n][sum+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(dp,arr,n-1,sum);
    }
    static boolean solve(int[][] dp, int[] arr, int index, int target){
        if(target==0) return true;
        if(index==0) return arr[0]==target;
        if(dp[index][target]!=-1){
            return dp[index][target]==1?true:false;
        }
        boolean nottake=solve(dp,arr,index-1,target);
        boolean take=false;
        if(target>=arr[index]){
            take=solve(dp,arr,index-1,target-arr[index]);
        }
        dp[index][target]=take||nottake?1:0;
        return dp[index][target]==1?true:false;
    }
}