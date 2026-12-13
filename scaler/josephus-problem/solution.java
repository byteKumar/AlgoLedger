public class Solution {
    public int solve(int A, int B) {
        if (A==1){
            return 1;
        }
        return (solve(A-1,B)+B-1)%A+1;
    }
}
