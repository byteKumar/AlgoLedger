/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i], i);
        }
        return buildTree(map, preorder, inorder, 0, preorder.length-1, 0, inorder.length-1);
    }

    public TreeNode buildTree(HashMap<Integer, Integer> map, int[] preorder, int[] inorder, int ps, int pe, int is, int ie) {
        if(ps>pe) return null;
        TreeNode node = new TreeNode(preorder[ps]);
        int index = map.get(node.val);

        int x = index + ps - is;

        node.left = buildTree(map, preorder, inorder, ps+1, x, is, index);
        node.right = buildTree(map, preorder, inorder, x+1, pe, index + 1, ie);
        return node;
    } 
}
