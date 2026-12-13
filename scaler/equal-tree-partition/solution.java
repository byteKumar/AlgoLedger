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
    private boolean finalAns;
    public int totalsum(TreeNode A) {
        if(A==null){
            return 0;
        }
        return totalsum(A.left) + totalsum(A.right) + A.val;
    }
    public int solve(TreeNode A) {
        finalAns = false;
        TreeNode node = A;
        int ans = totalsum(node);
        solve(A, ans);
        return finalAns ? 1 : 0;
    }
    public int solve(TreeNode A, int sum) {
        if(A==null) {
            return 0;
        }
        int l = solve(A.left, sum);
        int r = solve(A.right, sum);
        if(l*2==sum || r*2==sum){
            finalAns = true;
        }
        return l+r+A.val;
    }
}
