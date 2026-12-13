public class Solution {
    public int solve(ArrayList<Integer> A) {
        Collections.sort(A);
        int diff = A.get(1) - A.get(0);
        for(int i=1;i<A.size();i++){
            if(A.get(i)-A.get(i-1)!=diff){
                return 0;
            }
        }
        return 1;
    }
}
