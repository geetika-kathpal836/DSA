class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int[] ans=new int[numCourses];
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
        int i=0;
        while(!q.isEmpty()){
            int vertex=q.poll();
            cnt++;
            ans[i++]=vertex;
            for(int it:adj.get(vertex)){
                indegree[it]--;
                if(indegree[it]==0){
                    q.offer(it);
                }
            }
        }
        if(cnt==numCourses) return ans;
        int[] ans2={};
        return ans2;
    }
}