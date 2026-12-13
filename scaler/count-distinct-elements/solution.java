public class Solution {
    public int solve(int[] A) {
        HashSet<Integer> ans=new HashSet<>();
        for(int i=0;i<A.length;i++){
            if(!ans.contains(A[i])){
                ans.add(A[i]);
            }
        }
        return ans.size();
    }
}
