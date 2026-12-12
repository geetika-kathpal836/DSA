class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(mpp.containsKey(nums[i])){
                mpp.put(nums[i],mpp.get(nums[i])+1);
            }else{
                mpp.put(nums[i],1);
            }
        }
        Integer[] arr=new Integer[nums.length];
        for(int i=0;i<nums.length;i++){
            arr[i]=nums[i];
        }
        int[] ans=new int[nums.length];
        Arrays.sort(arr,(a,b)->{
            if(mpp.get(a).equals(mpp.get(b))){
                return b-a;
            }
            return mpp.get(a)-mpp.get(b);
        });
        for(int i=0;i<nums.length;i++){
            ans[i]=arr[i];
        }
        return ans;
    }
}