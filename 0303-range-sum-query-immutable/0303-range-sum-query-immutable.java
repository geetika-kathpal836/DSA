class NumArray {
    int[] obj;
    public NumArray(int[] nums) {
        obj=nums;
    }
    
    public int sumRange(int left, int right) {
        int size= right-left+1;
        int[] prefixsum=new int[size];
        int j=0;
        for(int i=left;i<=right;i++){
            if(i==left){
                prefixsum[j]=obj[i];
            }else{
                prefixsum[j]=obj[i]+prefixsum[j-1];
            }
            j++;
        }
        return prefixsum[size-1];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */