public class Solution {
    public int solve(int A, ArrayList<Integer> B, ArrayList<ArrayList<Integer>> C, int D) {
        int[] parent = new int[A+1];
        int[] size = new int[A+1];
        long[] strength = new long[A+1];

        for(int i=1;i<=A;i++){
            parent[i]=i;
            size[i]=1;
            strength[i]=B.get(i-1);
        }

        for(ArrayList<Integer> node: C){
            int u = find(node.get(0), parent);
            int v = find(node.get(1), parent);

            if(u==v) continue;

            if(size[u]<size[v]){
                int temp = u;
                u = v;
                v = temp;
            }

            parent[v]=u;
            size[u]+=size[v];
            strength[u]+=strength[v];
            
        }

        int ans = 0;
        for(int i=1;i<=A;i++){
            if(parent[i]==i && strength[i]>=D){
                ans++;
            }
        }
        return ans;
    }

    public int find(int person, int[] parent) {
        if(parent[person]!=person){
            parent[person]=find(parent[person], parent);
        }
        return parent[person];
    }
}
