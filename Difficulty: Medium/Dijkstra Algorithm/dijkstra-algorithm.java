class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
        // code here
        ArrayList<Integer> ans=new ArrayList<>(Collections.nCopies(adj.size(),Integer.MAX_VALUE));
        TreeSet<Pair> st=new TreeSet<>();
        ans.set(src,0);
        st.add(new Pair(0,src));
        while(!st.isEmpty()){
            Pair p=st.pollFirst();
            int currdistance=p.distance;
            int currnode=p.node;
            for(int i=0;i<adj.get(currnode).size();i++){
                int adjnode=adj.get(currnode).get(i).get(0);
                int dist=adj.get(currnode).get(i).get(1);
                if(currdistance+dist<ans.get(adjnode)){
                    if(ans.get(adjnode)!=Integer.MAX_VALUE){
                        st.remove(new Pair(ans.get(adjnode),adjnode));
                    }
                    ans.set(adjnode,currdistance+dist);
                    st.add(new Pair(ans.get(adjnode),adjnode));
                }
            }
        }
        return ans;
    }
}
class Pair implements Comparable<Pair>{
    int distance;
    int node;
    Pair(int distance, int node){
        this.distance=distance;
        this.node=node;
    }
    @Override
    public int compareTo(Pair other){
        if(this.distance!=other.distance){
            return Integer.compare(this.distance,other.distance);
        }else{
            return Integer.compare(this.node,other.node);
        }
    }
}
