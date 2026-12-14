class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        if(sum%2!=0) return false;
        int target=sum/2;
        int[][] dp=new int[nums.length][target+1];
        for(int i=0;i<nums.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(dp,nums,nums.length-1,target);
    }
    public boolean solve(int[][] dp, int[] nums, int index, int target){
        if(target==0) return true;
        if(index==0) return nums[0]==target;
        if(dp[index][target]!=-1){
            return dp[index][target]==1?true:false;
        }
        boolean nottake=solve(dp,nums,index-1,target);
        boolean take=false;
        if(nums[index]<=target){
            take=solve(dp,nums,index-1,target-nums[index]);
        }
        dp[index][target]=nottake||take?1:0;
        return dp[index][target]==1?true:false;
    }
}