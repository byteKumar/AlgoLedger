class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];
        for(int[] node: prerequisites){
            int course = node[0];
            int preq = node[1];
            graph.get(preq).add(course);
            indegree[course]++;
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }
        int ans = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            ans++;

            for(int course : graph.get(node)){
                indegree[course]--;
                if(indegree[course]==0){
                    q.offer(course);
                }
            }
        }
        return ans == numCourses;
    }
}
