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
    // DO NOT MODIFY THE ARGUMENTS WITH "final" PREFIX. IT IS READ ONLY
    public TreeNode sortedArrayToBST(final List<Integer> A) {
        return sortedArrayToBST(A, 0, A.size()-1);
    }

    public TreeNode sortedArrayToBST(final List<Integer> A, int low, int high) {
        if (low>high) return null;
        int mid = (low+high)/2;
        TreeNode root = new TreeNode(A.get(mid));
        root.left = sortedArrayToBST(A, low, mid-1);
        root.right = sortedArrayToBST(A, mid+1, high);
        return root;
    }
}
