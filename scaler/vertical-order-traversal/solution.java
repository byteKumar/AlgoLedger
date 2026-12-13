/**
 * Definition for binary tree
 * class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) {
 *      val = x;
 *      left=null;
 *      right=null;
 *     }
 * }
 */
class Pair {
    TreeNode node;
    int level;
    Pair(TreeNode node, int level){
        this.node = node;
        this.level = level;
    }
}
public class Solution {
    public ArrayList<ArrayList<Integer>> verticalOrderTraversal(TreeNode A) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        Deque<Pair> q = new ArrayDeque<>();

        q.offer(new Pair(A, 0));
        int minD = 0;
        int maxD = 0;

        while(!q.isEmpty()){
            Pair node = q.poll();
            TreeNode curr = node.node;
            int dist = node.level;

            map.computeIfAbsent(dist, k -> new ArrayList<>()).add(curr.val);
            minD = Math.min(minD, dist);
            maxD = Math.max(maxD, dist);

            if(curr.left!=null){
                q.offer(new Pair(curr.left, dist-1));
            }

            if(curr.right!=null){
                q.offer(new Pair(curr.right, dist+1));
            }
        }

        ArrayList<ArrayList<Integer>> finalAns = new ArrayList<>();
        for(int i=minD;i<=maxD;i++){
            finalAns.add(map.get(i));
        }
        return finalAns;
    }
}
