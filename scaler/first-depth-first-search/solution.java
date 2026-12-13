public class Solution {
    // DO NOT MODIFY THE LIST. IT IS READ ONLY
    public int solve(ArrayList<Integer> A, final int B, final int C) {
        int n = A.size();
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for(int i=0;i<=n;i++){
            graph.add(new ArrayList<>());
        }

        for(int i=1;i<n;i++) {
            graph.get(A.get(i)).add(i+1);
        }

        return dfs(C, B, graph) ? 1 : 0;
    }

    public boolean dfs(int town, int target, ArrayList<ArrayList<Integer>> graph) {
        if(target==town) return true;

        for(int node: graph.get(town)) {
            if(dfs(node, target, graph)) {
                return true;
            }
        }
        return false;
    }
}
