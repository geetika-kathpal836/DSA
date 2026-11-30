class Solution {
    public int rob(int[] nums) {
        int[] dp=new int[nums.length];
        Arrays.fill(dp,-1);
        return solve(nums,dp,nums.length-1);
    }
    public int solve(int[] nums, int[] dp, int index){
        if(index==0) return nums[0];
        if(dp[index]!=-1) return dp[index];
        int pick=nums[index];
        if(index>1){
            pick+=solve(nums,dp,index-2);
        }
        int notpick=0+solve(nums,dp,index-1);
        return dp[index]=Math.max(pick,notpick);
    }
}