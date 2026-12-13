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
        int min = Math.min(B,C);
        int max = Math.max(B,C);
        TreeNode temp = A;

        while(A!=null) {
            if(temp.val>max){
                temp = temp.left;
            } else if (temp.val<min) {
                temp = temp.right;
            } else {
                return temp.val;
            }
        }
        return -1;
    }
}
