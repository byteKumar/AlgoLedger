public class Codec {

    public String serialize(TreeNode root) {
        if(root==null) return "N";
        Queue<TreeNode> q = new LinkedList<>();
        StringBuilder res = new StringBuilder(); 
        q.offer(root);

        while(!q.isEmpty()){
            TreeNode node = q.poll();
            if(node==null) {
                res.append("N,");
            } else {
                res.append(node.val).append(",");
                q.offer(node.left);
                q.offer(node.right);
            }
        }
        return res.toString();
    }

    public TreeNode deserialize(String data) {
        String[] vals = data.split(",");
        if(vals[0]=="N") return null;

        TreeNode root = new TreeNode(Integer.parseInt(vals[0]));
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int index = 1;

        while(!q.isEmpty()) {
            TreeNode node = q.poll();
            if(!vals[index].equals("N")) {
                node.left = new TreeNode(Integer.parseInt(vals[index]));
                q.offer(node.left);
            }
            index++;
            if(!vals[index].equals("N")) {
                node.right = new TreeNode(Integer.parseInt(vals[index]));
                q.offer(node.right);
            }
            index++;
        }
        return root;
    }
}
