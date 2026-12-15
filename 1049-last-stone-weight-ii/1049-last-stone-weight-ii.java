class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n=stones.length;
        int totalsum=0;
        for(int i=0;i<n;i++){
            totalsum+=stones[i];
        }
        boolean[][] dp=new boolean[n][totalsum+1];
        for(int i=0;i<n;i++){
            dp[i][0]=true;
        }
        if(stones[0]<=totalsum){
            dp[0][stones[0]]=true;
        }
        for(int i=1;i<n;i++){
            for(int target=1;target<=totalsum;target++){
                boolean nottake=dp[i-1][target];
                boolean take=false;
                if(target>=stones[i]){
                    take=dp[i-1][target-stones[i]];
                }
                dp[i][target]=nottake||take;
            }
        }
        int mini=Integer.MAX_VALUE;
        for(int i=0;i<=totalsum/2;i++){
            if(dp[n-1][i]==true){
                int s1=i;
                int s2=totalsum-s1;
                mini=Math.min(mini,Math.abs(s1-s2));
            }
        }
        return mini;
    }
}