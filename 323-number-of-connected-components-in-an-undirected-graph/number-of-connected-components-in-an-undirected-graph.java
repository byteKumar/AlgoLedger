class Solution {
    public int countComponents(int n, int[][] edges) {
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
        int ans = 0;

        for(int start=0;start<n;start++){
            if(visited[start]==true){
                continue;
            }

            ans++;
            q.offer(start);
            visited[start]=true;

            while(!q.isEmpty()){
                int node = q.poll();

                for(int ni:graph.get(node)){
                    if(!visited[ni]){
                        visited[ni]=true;
                        q.offer(ni);
                    }
                }
            }
        }
        return ans;
    }
}
