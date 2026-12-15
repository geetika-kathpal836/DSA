class Solution {
    static int perfectSum(int[] arr, int target) {
        // code here
        int[][] dp=new int[arr.length][target+1];
        for(int i=0;i<arr.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(arr,target,dp,arr.length-1);
    }
    static int solve(int[] arr, int target, int[][] dp, int index){
        if(index==0){
            if(target==0 && arr[0]==0) return 2;
            if(arr[0]==target || target==0) return 1;
            return 0;
        }
        if(dp[index][target]!=-1) return dp[index][target];
        int nottake=solve(arr,target,dp,index-1);
        int take=0;
        if(target>=arr[index]){
            take=solve(arr,target-arr[index],dp,index-1);
        }
        return dp[index][target]=nottake+take;
    }
}