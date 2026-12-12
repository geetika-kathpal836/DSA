
class Solution {
    static boolean pairInSortedRotated(int arr[], int target) {
        // Your code here
        HashMap<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            mpp.put(arr[i],i);
        }
        for(int i=0;i<arr.length;i++){
            if(mpp.containsKey(target-arr[i])){
                if(i!=mpp.get(target-arr[i])){
                    return true;
                }
            }    
        }
        return false;
    }
}
