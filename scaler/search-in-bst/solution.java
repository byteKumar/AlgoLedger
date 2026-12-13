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
    public int solve(TreeNode A, int B) {
        if(A==null){
            return 0;
        }
        TreeNode curr = A;
        while(curr!=null){
            if(curr.val==B){
                return 1;
            }
            if(curr.val<B){
                curr = curr.right;
            }
            if(curr.val>B){
                curr = curr.left;
            }
        }
        return 0;
    }
}
