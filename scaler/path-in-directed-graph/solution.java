public class Solution {
    public int solve(int A, ArrayList<ArrayList<Integer>> B) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for(int i=0;i<=A;i++){
            ans.add(new ArrayList<>());
        }

        for(ArrayList<Integer> list:B) {
            int u = list.get(0);
            int v = list.get(1);
            ans.get(u).add(v);
        }

        boolean[] visited = new boolean[A+1];
        Queue<Integer> q = new LinkedList<>();

        visited[1]=true;
        q.offer(1);

        while(!q.isEmpty()){
            int node = q.poll();
            if(node==A) return 1;

            for(int next: ans.get(node)){
                if (visited[next]==false) {
                    q.offer(next);
                    visited[next]=true;
                }
            }
        }
        return 0;
    }
}
