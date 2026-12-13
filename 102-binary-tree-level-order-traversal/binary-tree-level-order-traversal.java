class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        Deque<TreeNode> ans1 = new ArrayDeque<>();
        if(root==null) return ans;
        ans1.offer(root);

        while(!ans1.isEmpty()){
            ArrayList<Integer> temp = new ArrayList<>();
            int size = ans1.size();

            for(int i=0;i<size;i++){
                TreeNode node = ans1.pop();
                temp.add(node.val);

                if(node.left!=null) {
                    ans1.offer(node.left);
                }
                if(node.right!=null) {
                    ans1.offer(node.right);
                }
            }
            ans.add(temp);
        }
        return ans;
    }
}
