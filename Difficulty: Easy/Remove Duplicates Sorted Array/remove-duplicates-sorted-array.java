class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        // code here
        ArrayList<Integer> arrl=new ArrayList<>();
        arrl.add(arr[0]);
        for(int i=1;i<arr.length;i++){
            if(arrl.get(arrl.size()-1)==arr[i]){
                continue;
            }else{
                arrl.add(arr[i]);
            }
        }
        return arrl;
    }
}
