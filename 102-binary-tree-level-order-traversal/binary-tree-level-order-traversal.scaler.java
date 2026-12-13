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
    public ArrayList<ArrayList<Integer>> solve(TreeNode A) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayDeque<TreeNode> ans1 = new ArrayDeque<>();
        ans1.offer(A);

        while(!ans1.isEmpty()){
            ArrayList<Integer> temp = new ArrayList<>();
            int size = ans1.size();

            for(int i=0;i<size;i++){
                TreeNode curr = ans1.poll();
                temp.add(curr.val);
                if(curr.left!=null){
                    ans1.offer(curr.left);
                }
                if(curr.right!=null){
                    ans1.offer(curr.right);
                }
            }
            ans.add(temp);
        }
        return ans;
    }
}
