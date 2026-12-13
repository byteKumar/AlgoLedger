public class Solution {
    public String addBinary(String A, String B) {
        long num1=0;
        long num2=0;
        long tens = 1;

        for(int i=A.length()-1;i>=0;i--){
            long aa=A.charAt(i) - '0';
            num1 = aa * tens + num1;
            tens *= 10;
        }

        tens = 1;

        for(int i=B.length()-1;i>=0;i--){
            long aa=B.charAt(i) - '0';
            num2 = aa * tens + num2;
            tens *= 10;
        }

        long finalSum = num1 + num2;
        String str = String.valueOf(finalSum);
        return str;
    }
}
