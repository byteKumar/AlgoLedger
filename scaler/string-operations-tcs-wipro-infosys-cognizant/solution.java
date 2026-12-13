public class Solution {
    public String solve(String A) {
        StringBuilder sb = new StringBuilder();
        sb.append(A);
        sb.append(sb);

        for(int i=0;i<sb.length();) {
            if(sb.charAt(i)>='A' && sb.charAt(i)<='Z') {
                sb.deleteCharAt(i);
            }
            else if (sb.charAt(i)=='a' || sb.charAt(i)=='e' || sb.charAt(i)=='i' || sb.charAt(i)=='o' || sb.charAt(i)=='u') {
                sb.setCharAt(i,'#');
                i++;
            } else {
                i++;
            }
        }

        String result = sb.toString();
        return result;
    }
}
