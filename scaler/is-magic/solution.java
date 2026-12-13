public class Solution {
    public int solve(int A) {
        if(A<10) {
            if (A==1){
                return 1; 
            } else {
                return 0;
            }
        }
        int sum=0;
        while(A>0){
            sum+=A%10;
            A=A/10;
        }
        A=sum;
        return solve(sum);
    }
}
