class Solution {
    public ArrayList<Integer> shortestPath(int V, int[][] edges) {
        // Code here
        ArrayList<Integer> ans=new ArrayList<>(Collections.nCopies(V,Integer.MAX_VALUE));
        ArrayList<ArrayList<Pair>> adj=new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<Pair>());
        }
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            int wt=edges[i][2];
            adj.get(u).add(new Pair(v,wt));
        }
        int[] vis=new int[V];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<V;i++){
            if(vis[i]==0){
                toposort(vis,st,i,adj);
            }
        }
        ans.set(0,0);
        while(!st.isEmpty()){
            int node=st.pop();
            for(int i=0;i<adj.get(node).size();i++){
                int v=adj.get(node).get(i).node;
                int wt=adj.get(node).get(i).weight;
                if(ans.get(node)!=Integer.MAX_VALUE){
                    if(ans.get(node)+wt<ans.get(v)) ans.set(v,ans.get(node)+wt);
                }
            }
        }
        for(int i=0;i<V;i++){
            if(ans.get(i)==Integer.MAX_VALUE) ans.set(i,-1);
        }
        return ans;
    }
    public void toposort(int[] vis, Stack<Integer> st, int vertex, ArrayList<ArrayList<Pair>> adj){
        vis[vertex]=1;
        for(Pair it:adj.get(vertex)){
            if(vis[it.node]==0){
                toposort(vis,st,it.node,adj);
            }
        }
        st.push(vertex);
    }
}
class Pair{
    int node;
    int weight;
    Pair(int node, int weight){
        this.node=node;
        this.weight=weight;
    }
}