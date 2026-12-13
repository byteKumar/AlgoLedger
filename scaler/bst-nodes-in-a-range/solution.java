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
    public int solve(TreeNode A, int B, int C) {
        if(A==null){
            return 0;
        }
        int count = 0;
        if(B<=A.val && A.val<=C){
            count++;
        }

        if(B<A.val) {
            count+=solve(A.left, B, C);
        }

        if(A.val<C) {
            count+=solve(A.right, B, C);
        }
        return count;
    }
}
