public class Solution {
    public int solve(int A, ArrayList<ArrayList<Integer>> B) {
        int[] parent = new int[A+1];
        int[] size = new int[A+1];
        for(int i=0;i<=A;i++){
            parent[i]=i;
            size[i]=1;
        }
        int ans = 0;
        for(ArrayList<Integer> node: B) {
            int u = node.get(0);
            int v = node.get(1);

            if(!union(u,v,parent,size)) ans++;
        }

        return ans;
    }

    public int find(int person, int[] parent) {
        if(parent[person]!=person) {
            parent[person]=find(parent[person], parent);
        }
        return parent[person];
    }

    public boolean union(int u, int v, int[] parent, int[] size) {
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
