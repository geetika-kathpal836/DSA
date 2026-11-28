class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] color=new int[graph.length];
        Arrays.fill(color,-1);
        for(int i=0;i<color.length;i++){
            if(color[i]==-1){
                if(bfs(color,i,graph)==false){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean bfs(int[]color, int node, int[][] graph){
        color[node]=0;
        Queue<Integer> q=new LinkedList<>();
        q.offer(node);
        while(!q.isEmpty()){
            int number=q.poll();
            for(int i=0;i<graph[number].length;i++){
                if(color[graph[number][i]]==-1){
                    q.offer(graph[number][i]);
                    color[graph[number][i]]=1-color[number];
                }else{
                    if(color[graph[number][i]]==color[number]) return false;
                }
            }
        }
        return true;
    }
}