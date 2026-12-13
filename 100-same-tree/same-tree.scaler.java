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
    public int isSameTree(TreeNode A, TreeNode B) {
        return isSameTree1(A, B) ? 1 : 0;
    }

    public boolean isSameTree1(TreeNode A, TreeNode B) {
        if(A==null && B!=null){
            return false;
        }
        if(A!=null && B==null){
            return false;
        }
        if(A==null && B==null){
            return true;
        }
        if(A.val == B.val) {
            return isSameTree1(A.left, B.left) && isSameTree1(A.right, B.right);
        } else {
            return false;
        }
    }
}
