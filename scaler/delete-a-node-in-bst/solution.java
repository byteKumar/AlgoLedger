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
    public int getMax(TreeNode A) {
        if(A==null) {
            return 0;
        }
        TreeNode temp = A;
        while(temp.right!=null){
            temp = temp.right;
        }
        return temp.val;
    }
    public TreeNode solve(TreeNode A, int B) {
        if(A==null){
            return null;
        }
        if(A.val<B){
            A.right = solve(A.right, B);
        } else if (A.val>B) {
            A.left = solve(A.left, B);
        }
        else {
            if(A.left==null && A.right==null){
                return null;
            }
            if(A.left==null) {
                return A.right;
            }
            if(A.right==null) {
                return A.left;
            }
            else {
                int max = getMax(A.left);
                A.val = max;
                A.left = solve(A.left, max);
            }
        }
        return A;
    }
}
