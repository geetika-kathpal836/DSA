class Solution {
    ArrayList<Integer> findTwoElement(int arr[]) {
        // code here
        Arrays.sort(arr);
        ArrayList<Integer> arrl=new ArrayList<>(Collections.nCopies(2,-1));
        for(int i=1;i<arr.length;i++){
            if(arr[i]-arr[i-1]==0){
                arrl.set(0,arr[i]);
            }else if(arr[i]-arr[i-1]==2){
                arrl.set(1,arr[i]-1);
            }
        }
        if(arr[0]!=1) arrl.set(1,1);
        if(arr[arr.length-1]!=arr.length) arrl.set(1,arr.length);
        return arrl;
    }
}
