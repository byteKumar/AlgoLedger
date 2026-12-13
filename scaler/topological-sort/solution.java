public class Solution {
    public ArrayList<Integer> solve(int A, ArrayList<ArrayList<Integer>> B) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        int[] indegree = new int[A+1];
        for(int i=0;i<=A;i++) {
            graph.add(new ArrayList<>());
        }
        for(ArrayList<Integer> node: B){
            int u = node.get(0), v = node.get(1);
            graph.get(u).add(v);
            indegree[v]++;
        }
        PriorityQueue<Integer> ready = new PriorityQueue<>();
        for(int i=1;i<=A;i++){
            if(indegree[i]==0) ready.offer(i);
        }
        ArrayList<Integer> order = new ArrayList<>();
        while(!ready.isEmpty()){
            int node = ready.poll();
            order.add(node);
            for(int n:graph.get(node)){
                indegree[n]--;
                if(indegree[n]==0) ready.offer(n);
            }
        }
        if(order.size()<A) return new ArrayList<>();
        return order;
    }
}
