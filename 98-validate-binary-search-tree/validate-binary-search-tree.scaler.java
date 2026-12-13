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
    public int isValidBST(TreeNode A) {
        if(isValidBST(A, Integer.MIN_VALUE, Integer.MAX_VALUE)){
            return 1;
        }
        return 0;
    }
    public boolean isValidBST(TreeNode A, int min, int max) {
        if(A==null){
            return true;
        }
        if(A.val<min){
            return false;
        }
        if(A.val>max){
            return false;
        }
        boolean left = isValidBST(A.left, min, A.val);
        boolean right = isValidBST(A.right, A.val, max);

        return left && right;
    }
}
