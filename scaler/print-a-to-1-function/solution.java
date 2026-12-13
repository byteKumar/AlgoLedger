public class Solution {
    public void aa(int A){
        if(A==0){
            return;
        }
        System.out.print(A+" ");
        aa(A-1);
    }
    public void solve(int A) {
        aa(A);
        System.out.println();
    }
}
