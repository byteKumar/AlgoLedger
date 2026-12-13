class Pair {
    TreeNode node;
    int level;
    Pair(TreeNode node, int level) {
        this.node = node;
        this.level = level;
    }
}
public class Solution {
    public ArrayList<Integer> solve(TreeNode A) {
        Deque<Pair> que = new ArrayDeque<>();
        que.offer(new Pair(A, 0));

        HashMap<Integer, TreeNode> map = new HashMap<>();
        map.put(0, A);

        while(!que.isEmpty()){
            Pair p = que.poll();
            TreeNode curr = p.node;
            int dist = p.level;

            if(!map.containsKey(dist)){
                map.put(dist, curr);
            }

            if(curr.left!=null){
                que.offer(new Pair(curr.left, dist-1));
            }

            if(curr.right!=null){
                que.offer(new Pair(curr.right, dist+1));
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();

        for(Map.Entry<Integer, TreeNode> entry: map.entrySet()){
            ans.add(entry.getValue().val);
        }

        return ans;

    }
}
