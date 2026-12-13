public class Solution {
    public TreeNode buildTree(HashMap<Integer, Integer> map, ArrayList<Integer> A, ArrayList<Integer> B, int sp, int ep, int si, int ei) {
        if(sp>ep){
            return null;
        }

        int node = A.get(sp);
        int index = map.get(node);
        TreeNode root = new TreeNode(node);
        int x = index - si + sp;
        root.left = buildTree(map, A, B, sp+1, x, si, index-1);
        root.right = buildTree(map, A, B, x+1, ep, index+1, ei);
        return root;
    }

    public TreeNode buildTree(ArrayList<Integer> A, ArrayList<Integer> B) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<B.size();i++){
            map.put(B.get(i), i);
        }
        return buildTree(map, A, B, 0, A.size()-1, 0, B.size()-1);
    }
}
