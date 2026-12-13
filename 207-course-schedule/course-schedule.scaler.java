public class Solution {
    public int solve(int A, ArrayList<Integer> B, ArrayList<Integer> C) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        int[] indegree = new int[A+1];
        for(int i=0;i<=A;i++){
            graph.add(new ArrayList<>());
        }
        for(int i=0;i<B.size();i++){
            int pre = B.get(i);
            int after = C.get(i);
            graph.get(pre).add(after);
            indegree[after]++;
        }
        Queue<Integer> ready = new ArrayDeque<>();
        for(int course=1;course<=A;course++){
            if(indegree[course]==0) ready.offer(course);
        }
        int completed = 0;
        while(!ready.isEmpty()){
            int node = ready.poll();
            completed++;
            for(int n: graph.get(node)){
                indegree[n]--;
                if(indegree[n]==0) ready.offer(n);
            }
        }
        return completed == A ? 1 : 0;
    }
}
