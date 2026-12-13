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
    int ans = Integer. MIN_VALUE;
    public int solve(TreeNode A) {
        solve1(A);
        return ans;
    }
    public int solve1(TreeNode A) {
        if(A==null){
            return -1;
        }
        int l = solve1(A.left);
        int r = solve1(A.right);

        ans = Math.max(ans, l+r+2);

        return Math.max(l,r)+1;
    }
}
