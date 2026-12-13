public class Solution {
    public String solve(String A) {
        char firstChar = 'z';
        int index = -1;
        for(int i=0;i<A.length()-1;i++) {
            if (A.charAt(i)<firstChar) {
                firstChar = A.charAt(i);
                index = i;
            }
        }

        char secondChar = 'z';

        for(int i=index+1;i<A.length();i++){
            if (A.charAt(i)<secondChar) {
                secondChar = A.charAt(i);
            }
        }

        return "" + firstChar+secondChar;
    }
}
