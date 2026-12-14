class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        if(sum%2!=0) return false;
        int target=sum/2;
        boolean[] prev=new boolean[target+1];
        prev[0]=true;
        if(nums[0]<=target){
            prev[nums[0]]=true;
        }
        for(int i=1;i<nums.length;i++){
            boolean[] curr=new boolean[target+1];
            curr[0]=true;
            for(int j=1;j<=target;j++){
                boolean nottake=prev[j];
                boolean take=false;
                if(nums[i]<=j){
                    take=prev[j-nums[i]];
                }
                curr[j]=nottake||take;
            }
            prev=curr;
        }
        return prev[target];
    }
    
}