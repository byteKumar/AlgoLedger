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
    public ArrayList<Integer> preorderTraversal(TreeNode A) {

        ArrayList<Integer> ans = new ArrayList<>();
        Stack<TreeNode> s1 = new Stack<>();
        TreeNode curr = A;
        while((curr!=null) || (!s1.isEmpty())){
            if(curr!=null) {
                ans.add(curr.val);
                s1.push(curr);
                curr=curr.left;
            } else {
                curr=s1.pop();
                curr=curr.right;
            }
        }
        return ans;
    }
}
