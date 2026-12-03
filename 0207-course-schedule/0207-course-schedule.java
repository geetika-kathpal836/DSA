class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int[] indegree=new int[numCourses];
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            int task=prerequisites[i][0];
            int prereq=prerequisites[i][1];
            adj.get(prereq).add(task);
            indegree[task]++;
        }
        Queue<Integer> q=new LinkedList<>();
        int cnt=0;
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }
        while(!q.isEmpty()){
            int vertex=q.poll();
            cnt++;
            for(int it:adj.get(vertex)){
                indegree[it]--;
                if(indegree[it]==0){
                    q.offer(it);
                }
            }
        }
        if(cnt==numCourses) return true;
        return false;
    }
}