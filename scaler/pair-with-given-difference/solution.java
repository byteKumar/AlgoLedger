public class Solution {
    public int solve(int[] A, int B) {
        HashSet<Integer> ans=new HashSet<>();
        for(int i=0;i<A.length;i++){
            if(ans.contains(A[i]-B) || ans.contains(A[i]+B)){
                return 1;
            }
            ans.add(A[i]);
        }
        return 0;
    }
}
