
public class Solution {
    public ArrayList<Integer> solve(TreeNode A) {
        ArrayList<Integer> ans = new ArrayList<>();
        Deque<TreeNode> ans1 = new ArrayDeque<>();

        ans1.offer(A);

        while(!ans1.isEmpty()){
            TreeNode curr = ans1.poll();
            
            if(curr==null){
                ans.add(-1);
                continue;
            }

            ans.add(curr.val);

            ans1.offer(curr.left);
            ans1.offer(curr.right);
        }

        return ans;
    }
}
