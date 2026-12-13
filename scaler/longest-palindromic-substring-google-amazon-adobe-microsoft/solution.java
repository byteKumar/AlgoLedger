public class Solution {
    public String max_string(String A,int l,int r){
        while((l>=0 && r<A.length()) && A.charAt(l)==A.charAt(r)){
            l--;
            r++;
        }
        //int start=l;
        return A.substring(l+1,r);
    }
    public String longestPalindrome(String A) {

        int n=A.length();
        if(n==0){
            return "";
        }
        String longest=A.substring(0,1);
        for(int i=0;i<n;i++){
            String p1=max_string(A,i-1,i+1);
            if(p1.length()>longest.length()){
                longest=p1;
            }
            String p2=max_string(A,i,i+1);
            if(p2.length()>longest.length()){
                longest=p2;
            }
        }
        return longest;
        // int maxlength=-1;
        // int aa=0;
        // StringBuilder st=new StringBuilder();
        // if(A.length()%2!=0){
        //     for(int i=0;i<A.length();i++){
        //         String length1=max_string(A,i-1,i+1);
        //         maxlength=Math.max(length1.length(),maxlength);
        //         if(length1.length()>maxlength){
        //             st.setLength(0);
        //             st.append(length1);
        //         }
        //     }
        //     return st.toString();
        //     //st=A.substring(maxlength,)
        // }else{
        //     for(int i=0;i<A.length();i++){
        //         String length1=max_string(A,i,i+1);
        //         maxlength=Math.max(length1.length(),maxlength);
        //         if(length1.length()>maxlength){
        //             st.setLength(0);
        //             st.append(length1);
        //         }
        //         //maxlength=Math.max(length1.length(),maxlength);
        //     }
        //     return st.toString();
        // }
    }
}
