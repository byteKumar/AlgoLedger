public class Solution {
    public int solve(ArrayList<Integer> A) {

        HashMap<Long, Long> ans = new HashMap<>();
        ans.put(0L, 1L);
        long count = 0;
        long mod = 1000000007;
        long sum = 0L;
        for(int i=0;i<A.size();i++) {
            sum = (sum+A.get(i))%mod;
            if(ans.containsKey(sum)){
                count+=ans.get(sum);
                ans.put(sum, ans.get(sum)+1);
            } else {
                ans.put(sum, 1L);
            }
        }

        return (int)count;
    }
}
