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

    public TreeNode buildTree(HashMap<Integer, Integer> map, ArrayList<Integer> A, ArrayList<Integer> B, int si, int se, int ps, int pe) {
        if(si>se) {
            return null;
        }

        int node = B.get(pe);
        int index = map.get(node);
        TreeNode root = new TreeNode(node);
        int x = index - si + ps - 1;
        root.left = buildTree(map, A, B, si, index - 1, ps, x);
        root.right = buildTree(map, A, B, index + 1, se, x+1, pe-1);
        return root;
    }
    

    public TreeNode buildTree(ArrayList<Integer> A, ArrayList<Integer> B) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<A.size();i++){
            map.put(A.get(i), i);
        }

        return buildTree(map, A, B, 0, A.size()-1, 0, B.size()-1);
    }
}
