public class Solution {
    public int solve(int A, Long B) {
        if(A==0){
            return 0;
        }
        int aa=solve(A-1,B/2);
        if(B%2==0){
            return aa;
        } 
        return 1-aa;
    }
}
