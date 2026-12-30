class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int candidate1=0;
        int candidate2=0;
        int count1=0;
        int count2=0;
        //finding the two suitable candidates
        for(int x:nums){
            if(x==candidate1){
                count1++;
            }else if(x==candidate2){
                count2++;
            }
            else if(count1==0){
                candidate1=x;
                count1=1;
            }
            else if(count2==0){
                candidate2=x;
                count2=1;
            }else{
                count1--;
                count2--;
            }
        }
        List<Integer> ls=new ArrayList<>();
        //verifying the frequencies
        count1=0;
        count2=0;
        for(int x:nums){
            if(x==candidate1) count1++;
            else if(x==candidate2) count2++;
        }
        if(count1>nums.length/3) ls.add(candidate1);
        if(count2>nums.length/3) ls.add(candidate2);
        return ls;
    }
}