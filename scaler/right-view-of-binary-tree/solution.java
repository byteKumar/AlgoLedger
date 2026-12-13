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
public class Solution {
    public ArrayList<Integer> solve(TreeNode A) {
        Deque<TreeNode> ans = new ArrayDeque<>();
        ArrayList<Integer> list = new ArrayList<>();
        TreeNode curr = A;
        ans.offer(A);

        while(!ans.isEmpty()){
            int size = ans.size();
            TreeNode last = ans.getLast();

            for(int i=0;i<size;i++){
                curr = ans.poll();
                
                if(curr.left!=null){
                    ans.offer(curr.left);
                }
                if(curr.right!=null){
                    ans.offer(curr.right);
                }
            }
            list.add(last.val);
        }
        return list;
    }
}
