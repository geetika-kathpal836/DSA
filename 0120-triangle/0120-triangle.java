class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n=triangle.size();
        List<Integer> next=new ArrayList<>();
        for(int i=0;i<n;i++){
            next.add(triangle.get(n-1).get(i));
        }
        for(int i=n-2;i>=0;i--){
            List<Integer> curr=new ArrayList<>(Collections.nCopies(i+1,0));
            for(int j=i;j>=0;j--){
                int down=triangle.get(i).get(j)+next.get(j);
                int diagonal=triangle.get(i).get(j)+next.get(j+1);
                curr.set(j,Math.min(down,diagonal));
            }
            next.clear();
            for(int k=0;k<curr.size();k++){
                next.add(curr.get(k));
            }
        }
        return next.get(0);
    }
}