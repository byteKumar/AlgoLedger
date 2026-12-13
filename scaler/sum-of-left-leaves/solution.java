public class Solution {
    public int solve(TreeNode A) {
        int sum = 0;
        if(A==null){
            return 0;
        }
        if(A.left!=null && A.left.left==null && A.left.right==null){
            sum+=A.left.val;
        }

        sum+=solve(A.left);
        sum+=solve(A.right);
        return sum;
    }
}
