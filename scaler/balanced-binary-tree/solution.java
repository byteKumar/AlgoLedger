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
    int balanced = 1;
    public int isBalanced(TreeNode A) {
        balance(A);
        return balanced;
    }
    public int balance(TreeNode A) {
        if(A==null){
            return 1;
        }

        int left = 1 + balance(A.left);
        int right = 1 + balance(A.right);
        if(Math.abs(left-right)>1){
            balanced = 0;
        }
        return Math.max(left,right);
    }
}
