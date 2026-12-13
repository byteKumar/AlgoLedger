public class Solution {
    public int solve(ArrayList<Character> A) {
        for(int i=0;i<A.size();i++) {
            if ( !((A.get(i)>='A' && A.get(i)<='Z') || (A.get(i)>='a' && A.get(i)<='z') || (A.get(i)>='0' && A.get(i)<='9')) ){
                return 0;
            }
        }
        return 1;
    }
}
