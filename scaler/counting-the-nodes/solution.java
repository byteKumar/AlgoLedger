public class Solution {
    public int solve(TreeNode A) {
        return solve(A, Integer.MIN_VALUE);
    }

    public int solve(TreeNode A, int max) {
        int count = 0;
        if(A==null){
            return 0;
        }
        if(A.val>max){
            max=A.val;
            count++;
        }
        count+=solve(A.left, max);
        count+=solve(A.right, max);
        return count;
    }
}
