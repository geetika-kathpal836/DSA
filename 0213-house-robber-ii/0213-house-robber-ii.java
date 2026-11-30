class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int prev1=nums[0];
        int prev2=0;
        for(int index=1;index<nums.length-1;index++){
            int pick=nums[index]+prev2;
            int notpick=0+prev1;
            int current=Math.max(pick,notpick);
            prev2=prev1;
            prev1=current;
        }
        int ans1=prev1;
        prev1=nums[1];
        prev2=0;
        for(int index=2;index<nums.length;index++){
            int pick=nums[index]+prev2;
            int notpick=0+prev1;
            int current=Math.max(pick,notpick);
            prev2=prev1;
            prev1=current;
        }
        int ans2=prev1;
        return Math.max(ans1,ans2);
    }
}