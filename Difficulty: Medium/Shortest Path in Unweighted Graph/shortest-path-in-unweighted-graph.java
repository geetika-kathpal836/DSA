class Solution {
    public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        // code here
        int v=adj.size();
        int[] dis=new int[v];
        Arrays.fill(dis,Integer.MAX_VALUE);
        Queue<Integer> q=new LinkedList<>();
        q.offer(src);
        dis[src]=0;
        int[] vis=new int[v];
        vis[src]=1;
        while(!q.isEmpty()){
            int node=q.poll();
            for(int i=0;i<adj.get(node).size();i++){
                if(dis[node]+1<dis[adj.get(node).get(i)]){
                    dis[adj.get(node).get(i)]=dis[node]+1;
                    q.offer(adj.get(node).get(i));
                }
            }
        }
        return (dis[dest]==Integer.MAX_VALUE)?-1:dis[dest];
    }
}
