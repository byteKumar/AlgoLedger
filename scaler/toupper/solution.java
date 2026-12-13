public class Solution {
    public ArrayList<Character> to_upper(ArrayList<Character> A) {
        for(int i=0;i<A.size();i++) {
            if (A.get(i)>='a' && A.get(i)<='z') {
                A.set(i,(char)('A' + A.get(i) - 'a'));
            }
        }
        return A;
    }
}
