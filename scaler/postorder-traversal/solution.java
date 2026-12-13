public class Solution {
    public ArrayList<Integer> postorderTraversal(TreeNode A) {

        ArrayList<Integer> ans = new ArrayList<>();
        Stack<TreeNode> s1 = new Stack<>();
        s1.push(A);

        while(!s1.isEmpty()){
            TreeNode curr = s1.pop();
            ans.add(curr.val);

            if(curr.left!=null){
                s1.push(curr.left);
            }

            if(curr.right!=null){
                s1.push(curr.right);
            }
        }

        int length = ans.size()-1;
        for(int i=0;i<ans.size()/2;i++){
            int temp = ans.get(i);
            ans.set(i, ans.get(length));
            ans.set(length, temp);
            length--;
        }
        return ans;
    }
}
