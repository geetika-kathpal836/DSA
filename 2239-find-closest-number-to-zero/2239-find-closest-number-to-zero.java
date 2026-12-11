class Solution {
    public int findClosestNumber(int[] nums) {
        int ans=Integer.MIN_VALUE;
        int dis=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            int absdiff=Math.abs(nums[i]-0);
            if(dis>absdiff){
                ans=nums[i];
                dis=absdiff;
            }else if(dis==absdiff){
                ans=Math.max(ans,nums[i]);
            }
        }
        return ans;
    }
}