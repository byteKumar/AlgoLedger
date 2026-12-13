class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(n-1!=edges.length ) return false;
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n];

        q.offer(0);
        visited[0]=true;
        int reached = 0;

        while(!q.isEmpty()){
            int node = q.poll();
            reached++;

            for(int ni:graph.get(node)){
                if(!visited[ni]){
                    visited[ni]=true;
                    q.offer(ni);
                }
            }
        }
        return reached == n;
    }
}
