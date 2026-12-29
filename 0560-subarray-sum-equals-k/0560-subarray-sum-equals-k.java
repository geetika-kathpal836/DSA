class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> mpp=new HashMap<>();
        mpp.put(0,1);
        int prefixsum=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            prefixsum+=nums[i];
            if(mpp.containsKey(prefixsum-k)){
                count+=mpp.get(prefixsum-k);
            }
            if(mpp.containsKey(prefixsum)){
                mpp.put(prefixsum,mpp.get(prefixsum)+1);
            }else{
                mpp.put(prefixsum,1);
            }
        }
        return count;
    }
}