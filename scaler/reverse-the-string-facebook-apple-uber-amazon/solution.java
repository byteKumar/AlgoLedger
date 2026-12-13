public class Solution {
    public String solve(String A) {
        StringBuilder st=new StringBuilder();
        for(int i=A.length()-1;i>=0;i--){
            st.append(A.charAt(i));
        }
        int start=0;
        int end=0;

        for(int i=0;i<st.length();i++){
            if(st.charAt(i)==' ' || i==st.length()-1){
                end=i-1;
                if(i==st.length()-1){
                    end=i;
                }
                while(start<end){
                    char temp=st.charAt(start);
                    st.setCharAt(start,st.charAt(end));
                    st.setCharAt(end,temp);
                    // st.charAt(start)=st.charAt(end);
                    // st.charAt(end)=temp;
                    start++;
                    end--;
                }
                start=i+1;
            }
        }

        return st.toString().trim();
    }
}
