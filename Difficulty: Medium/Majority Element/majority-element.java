class Solution {
    int majorityElement(int arr[]) {
        // code here
        HashMap<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(!mpp.containsKey(arr[i])){
                mpp.put(arr[i],1);
            }else{
                mpp.put(arr[i],mpp.get(arr[i])+1);
            }
        }
        for(Map.Entry<Integer,Integer> it: mpp.entrySet()){
            if(it.getValue()>(arr.length/2)) return it.getKey();
        }
        return -1;
    }
}