public class Solution {
    public int solve(String A,int i, int j) {
        if (i>j){
            return 1;
        }
        if(A.charAt(i)!=A.charAt(j)){
            return 0;
        }
        return solve(A,i+1,j-1);
    }
    public int solve(String A) {
        int i = 0;
        int j = A.length()-1;

        return solve(A,i,j);
    }
}
