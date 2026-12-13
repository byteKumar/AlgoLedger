public class Solution {
    public int solve(String A) {
        int count = 0;
        for(int i=0;i<A.length();i++) {
            if(A.charAt(i)=='b'){
                if(A.length()-i > 2){
                    if(A.charAt(i+1)=='o' && A.charAt(i+2)=='b'){
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
