public class Solution {
    public int solve(int A, ArrayList<ArrayList<Integer>> B, ArrayList<ArrayList<Integer>> C) {
        int MOD = 1000000007;
        int[] parent = new int[A+1];
        int[] size = new int[A+1];
        boolean[] walks = new boolean[A+1];
        int groups = A;

        for(int i=1;i<=A;i++){
            parent[i]=i;
            size[i]=1;
        }

        for(ArrayList<Integer> node: B) {
            int u = node.get(0);
            int v = node.get(1);

            walks[u] = true;
            walks[v] = true;
            if(union(u,v,parent,size)) groups--;
        }

        for(ArrayList<Integer> node: C) {
            int u = node.get(0);
            int v = node.get(1);

            if(walks[u] || walks[v]) return 0;
            if(union(u,v,parent,size)) groups--;
        }

        long ways = 1;
        for(int i=0;i<groups;i++){
            ways = (ways * 2) % MOD;
        }
        return (int) ways;
    }

    private int find(int person, int[] parent) {
        if(parent[person]!=person) {
            parent[person] = find(parent[person], parent);
        }
        return parent[person];
    }

    private boolean union(int u, int v, int[] parent, int[] size) {
        int rootu = find(u, parent);
        int rootv = find(v, parent);

        if(rootu==rootv) return false;

        if(size[rootu]<size[rootv]) {
            int temp = rootu;
            rootu = rootv;
            rootv = temp;
        }

        parent[rootv] = rootu;
        size[rootu] += size[rootv];
        return true;
    }
}
