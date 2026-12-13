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
    public int lca(TreeNode A, int B, int C) {
        if(!find(A, B) || !find(A, C)) return -1;
        TreeNode temp = findLCA(A, B, C);
        if(temp==null) return -1;
        return temp.val;
    }
    public TreeNode findLCA(TreeNode A, int B, int C) {
        if(A==null) return null;
        if(A.val==B || A.val==C) return A;
        TreeNode left = findLCA(A.left, B,C);
        TreeNode right = findLCA(A.right, B,C);

        if(left!=null && right!=null) return A;
        return left!=null ? left : right;

    }
    public boolean find(TreeNode A, int val) {
        if(A==null) return false;
        if(A.val==val) return true;
        return find(A.left, val) || find(A.right, val);
    }
}
