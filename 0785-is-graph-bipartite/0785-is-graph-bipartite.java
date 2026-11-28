class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] colorarr=new int[graph.length];
        Arrays.fill(colorarr,-1);
        for(int i=0;i<colorarr.length;i++){
            if(colorarr[i]==-1){
                if(dfs(colorarr,i,graph,0)==false){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean dfs(int[]colorarr, int node, int[][] graph, int color){
        colorarr[node]=color;
        for(int i=0;i<graph[node].length;i++){
            if(colorarr[graph[node][i]]==-1){
                if(dfs(colorarr,graph[node][i],graph,1-colorarr[node])==false) return false;
            }else{
                if(colorarr[graph[node][i]]==colorarr[node]) return false;
            }
        }
        return true;
    }
}