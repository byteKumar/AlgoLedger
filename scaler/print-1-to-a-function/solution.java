public class Solution {
    public void solv(int A){
        if (A == 0){
            return;
        }
        solv(A - 1);
        System.out.print(A+" ");
    }

    public void solve(int A) {
        solv(A);
        System.out.println();
    }
}
