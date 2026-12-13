public class Solution {
    public TreeNode solve(ArrayList<Integer> A) {
        TreeNode root = new TreeNode(A.get(0));
        Deque<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int i = 1;

        while(!q.isEmpty()){
            TreeNode curr = q.poll();
            if(curr==null){
                continue;
            }

            int varL = A.get(i);
            int varR = A.get(i+1);
            i+=2;

            if(varL!=-1){
                curr.left=new TreeNode(varL);
            }
            if(varL==-1){
                curr.left=null;
            }
            if(varR!=-1){
                curr.right=new TreeNode(varR);
            }
            if(varR==-1){
                curr.right=null;
            }

            q.offer(curr.left);
            q.offer(curr.right);
        }
        return root;
    }
}
