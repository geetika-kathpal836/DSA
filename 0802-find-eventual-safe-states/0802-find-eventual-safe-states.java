class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> ans=new ArrayList<>();
        int[] vis=new int[graph.length];
        int[] pathvis=new int[graph.length];
        //int[] check=new int[graph.length];
        for(int i=0;i<graph.length;i++){
            if(vis[i]==0){
                dfs(graph,vis,pathvis,ans,i);
            }
        }
        Collections.sort(ans);
        return ans;
    }
    public boolean dfs(int[][] graph, int[] vis, int[] pathvis, List<Integer> check,int vertex){
        vis[vertex]=1;
        pathvis[vertex]=1;
        for(int i=0;i<graph[vertex].length;i++){
            if(vis[graph[vertex][i]]==0){
                if(dfs(graph,vis,pathvis,check,graph[vertex][i])==true) return true;   //cycle found
            }
            else if(pathvis[graph[vertex][i]]==1) return true;
        }
        pathvis[vertex]=0;
        check.add(vertex);
        return false;
    }
}