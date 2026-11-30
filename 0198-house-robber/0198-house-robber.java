class Solution {
    public int rob(int[] nums) {
        int[] dp=new int[nums.length];
        dp[0]=nums[0];
        for(int index=1;index<nums.length;index++){
            int pick=nums[index];
            if(index>1){
                pick+=dp[index-2];
            }
            int notpick=0+dp[index-1];
            dp[index]=Math.max(pick,notpick);
        }
        return dp[nums.length-1];
    }
}