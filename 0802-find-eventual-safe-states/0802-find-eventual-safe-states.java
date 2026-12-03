class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> ans=new ArrayList<>();
        ArrayList<ArrayList<Integer>> arrl=new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            arrl.add(new ArrayList<>());
        }
        int[] indegree=new int[graph.length];
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                arrl.get(graph[i][j]).add(i);
                indegree[i]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }
        while(!q.isEmpty()){
            int vertex=q.poll();
            ans.add(vertex);
            for(int it: arrl.get(vertex)){
                indegree[it]--;
                if(indegree[it]==0){
                    q.offer(it);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}