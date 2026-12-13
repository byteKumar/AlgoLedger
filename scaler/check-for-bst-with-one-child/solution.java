public class Solution {
    public String solve(ArrayList<Integer> A) {
        int left = Integer.MIN_VALUE;
        int right = Integer.MAX_VALUE;
        int root = A.get(0);

        for(int i=1;i<A.size();i++){
            if(A.get(i)<root){
                right = root;
            } else {
                left = root;
            }
            if(A.get(i)<left || A.get(i)>right) {
                return "NO";
            }
            root = A.get(i);
        }
        return "YES";
    }
}
