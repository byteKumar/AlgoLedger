public class Solution {
    public String solve(String A) {
        StringBuilder st=new StringBuilder();
        for(int i=A.length()-1;i>=0;i--){
            st.append(A.charAt(i));
        }
        return st.toString();
    }
}
