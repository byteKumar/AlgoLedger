public class Solution {
    public ArrayList<Character> to_lower(ArrayList<Character> A) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<A.size();i++) {
            if (A.get(i)>='A' && A.get(i)<='Z') {
                A.set(i,(char)(A.get(i)+32));
            }
        }
        return A;
    }
}
