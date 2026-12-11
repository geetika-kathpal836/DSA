class Solution {
    public double findMedian(int[] arr) {
        // Code here.
        Arrays.sort(arr);
        if(arr.length%2!=0){
            return (double) (arr[arr.length/2]);
        }
        int a=arr[arr.length/2 -1];
        int b=arr[arr.length/2];
        return (a+b)/2.0;
    }
}
