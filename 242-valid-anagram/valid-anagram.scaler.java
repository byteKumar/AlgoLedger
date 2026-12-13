public class Solution {
    public int solve(String A, String B) {
        if (A.length()!=B.length()){
            return 0;
        }
        int ans[] = new int[26];
        for(int i=0;i<A.length();i++){
            ans[A.charAt(i)-'a']++;
        }
        int ans1[] = new int[26];
        for(int i=0;i<B.length();i++){
            ans1[B.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++) {
            if(ans[i]!=ans1[i]){
                return 0;
            }
        }
        return 1;
    }
}
