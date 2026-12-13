public class Solution {
    public int solve(int A, ArrayList<ArrayList<Integer>> B) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int i=0;i<=A;i++){
            ans.add(new ArrayList<>());
        }

        for(ArrayList<Integer> a:B){
            int u = a.get(0);
            int v = a.get(1);
            ans.get(u).add(v);
        }

        boolean[] visited = new boolean[A+1];
        boolean[] path = new boolean[A+1];

        for(int i=0;i<=A;i++) {
            if(!visited[i]){
                if(dfs(ans, i, visited, path)==true) {
                    return 1;
                }
            }
        }
        return 0;
    }

    public boolean dfs(ArrayList<ArrayList<Integer>> adj, int index, boolean[] visited, boolean[] path) {
        visited[index]=true;
        path[index]=true;

        for(int node: adj.get(index)) {
            if(path[node]==true) return true;

            if(!visited[node] && dfs(adj, node, visited, path)) return true;
        } 
        path[index]=false;
        return false;
    }
}
