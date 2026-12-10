class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
        // code here
        PriorityQueue<Pair> pq=new PriorityQueue<Pair>((x,y)->x.distance-y.distance);
        ArrayList<Integer> ans=new ArrayList<>(Collections.nCopies(adj.size(),Integer.MAX_VALUE));
        ans.set(src,0);
        pq.offer(new Pair(0,src));
        while(!pq.isEmpty()){
            Pair p=pq.poll();
            int currdistance=p.distance;
            int currnode=p.node;
            for(int i=0;i<adj.get(currnode).size();i++){
                int node=adj.get(currnode).get(i).get(0);
                int dist=adj.get(currnode).get(i).get(1);
                if(currdistance+dist<ans.get(node)){
                    pq.offer(new Pair(currdistance+dist,node));
                    ans.set(node,currdistance+dist);
                }
            }
        }
        return ans;
    }
}
class Pair{
    int distance;
    int node;
    Pair(int distance, int node){
        this.distance=distance;
        this.node=node;
    }
}