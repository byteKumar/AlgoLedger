public class Solution {
    ArrayList<Integer> solve(int A) {
        if(A==1){
            ArrayList<Integer> v2 = new ArrayList<>();
            v2.add(0);
            return v2;
        }
        ArrayList<Integer> v1 = solve(A-1);
        ArrayList<Integer> v2 = new ArrayList<>();
        for(int i=0;i<v1.size();i++){
            if(v1.get(i)==0){
                v2.add(0);
                v2.add(1);
            } else {
                v2.add(1);
                v2.add(0);
            }
        }
        return v2;
    }
    public int solve(int A, int B) {
        return solve(A).get(B);
    }
}
