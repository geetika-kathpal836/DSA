class Solution {
    public int minDifference(int arr[]) {
        // code here
        int totalsum=0;
        for(int i=0;i<arr.length;i++){
            totalsum+=arr[i];
        }
        boolean[][] dp=new boolean[arr.length][totalsum+1];
        for(int i=0;i<arr.length;i++){
            dp[i][0]=true;
        }
        if(arr[0]<=totalsum){
            dp[0][arr[0]]=true;
        }
        for(int ind=1;ind<arr.length;ind++){
            for(int target=1;target<=totalsum;target++){
                boolean nottake=dp[ind-1][target];
                boolean take=false;
                if(arr[ind]<=target){
                    take=dp[ind-1][target-arr[ind]];
                }
                dp[ind][target]=nottake||take;
            }
        }
        int mini=Integer.MAX_VALUE;
        for(int i=0;i<=totalsum/2;i++){
            if(dp[arr.length-1][i]==true){
                int s1=i;
                int s2=totalsum-i;
                mini=Math.min(mini,Math.abs(s1-s2));
            }
        }
        return mini;
    }
}
