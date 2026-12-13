public class Solution {
    public String longestCommonPrefix(String[] A) {
        int n=A.length;
        int count=0;
        int aa=0;
        int min=Integer.MAX_VALUE;
        int index=-1;
        for(int i=0;i<A.length;i++){
            if(A[i].length()<min){
                min=A[i].length();
                index=i;
            }
        }
        for(int i=0;i<min;i++){
            char a=A[0].charAt(i);
            for(int j=1;j<A.length;j++){
                if(A[j].charAt(i)!=a){
                    return A[0].substring(0,count);
                }
            }
            count++;
        }
        return A[0].substring(0,count);
    }
}
