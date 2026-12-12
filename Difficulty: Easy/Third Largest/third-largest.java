class Solution {
    public int thirdLargest(List<Integer> arr) {
        // code here
        int fmaxi=Integer.MIN_VALUE;
        int smaxi=Integer.MIN_VALUE;
        int tmaxi=Integer.MIN_VALUE;
        for(int i=0;i<arr.size();i++){
            if(fmaxi<=arr.get(i)){
                tmaxi=smaxi;
                smaxi=fmaxi;
                fmaxi=arr.get(i);
            }
            else if(fmaxi>arr.get(i)){
                if(smaxi<=arr.get(i)){
                    tmaxi=smaxi;
                    smaxi=arr.get(i);
                }else if(smaxi>arr.get(i)){
                    if(tmaxi<=arr.get(i)){
                        tmaxi=arr.get(i);
                    }
                }
            }
        }
        if(tmaxi==Integer.MIN_VALUE){
            if(arr.size()>=3){
                tmaxi=smaxi;
                if(tmaxi==Integer.MIN_VALUE){
                    tmaxi=fmaxi;
                }
            }
            else{
                tmaxi=-1;
            }
        }
        return tmaxi;
    }
}