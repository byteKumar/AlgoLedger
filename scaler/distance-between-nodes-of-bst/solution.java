public class Solution {
    public int solve(TreeNode A, int B, int C) {
        if(B>C){
            int temp = B;
            B=C;
            C=temp;
        }
        return solve1(A, B, C);
    }
    public int dist(TreeNode A, int num) {
        if(A.val==num) return 0;
        if(A.val<num) return dist(A.right, num) + 1;
        return dist(A.left, num) + 1;
    }
    public int solve1(TreeNode A, int B, int C) {
        if(A == null) return 0;
        if(A.val<B) return solve1(A.right, B, C);
        if(A.val>B && A.val>C) return solve1(A.left, B, C);
        if(A.val>=B && A.val<=C) return dist(A, B) + dist(A, C);
        return 0;
    }
}
