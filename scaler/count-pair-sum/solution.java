public class Solution {
    public int solve(int[] A, int B) {
        int mod=1000000007;
        int count=0;
        HashMap<Integer,Integer> ans=new HashMap<>();
        for(int i=0;i<A.length;i++){
            int aa=B-A[i];
            if(ans.containsKey(aa)){
                count=(count+ans.get(aa))%mod;
            }
            ans.put(A[i],ans.getOrDefault(A[i],0)+1);
        }
        return count;
    }
}
