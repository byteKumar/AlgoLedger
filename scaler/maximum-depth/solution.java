public class Solution {
    public ArrayList<Integer> solve(int A, ArrayList<Integer> B, ArrayList<Integer> C, ArrayList<Integer> D, ArrayList<Integer> E, ArrayList<Integer> F) {
        ArrayList<ArrayList<Integer>> graphs = new ArrayList<>();
        for(int i=0;i<=A;i++) graphs.add(new ArrayList<>());
        for(int i=0;i<B.size();i++){
            int u = B.get(i), v = C.get(i);
            graphs.get(u).add(v);
            graphs.get(v).add(u);
        }
        ArrayList<ArrayList<Integer>> levels = new ArrayList<>();
        boolean[] visisted = new boolean[A+1];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(1);
        visisted[1]=true;
        while(!queue.isEmpty()){
            int levelSize = queue.size();
            ArrayList<Integer> level = new ArrayList<>();
            for(int i=0;i<levelSize;i++){
                int node = queue.poll();
                level.add(D.get(node-1));
                for(int neighbors: graphs.get(node)){
                    if(!visisted[neighbors]){
                        visisted[neighbors]=true;
                        queue.offer(neighbors);
                    }
                }
            }
            Collections.sort(level);
            levels.add(level);
        }
        ArrayList<Integer> answer = new ArrayList<>();
        for(int i=0;i<E.size();i++) {
            int level = E.get(i) % levels.size();
            int target = F.get(i);
            answer.add(firstPass(levels.get(level), target));
        }
        return answer;
    }
    public int firstPass(ArrayList<Integer> values, int target) {
        int left = 0, right = values.size()-1, ans = -1;
        while(left<=right){
            int mid = left + (right-left)/2;
            if(values.get(mid)>=target){
                ans = values.get(mid);
                right=mid-1;
            } else left = mid+1;
        }
        return ans;
    }
}
