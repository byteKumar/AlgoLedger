public class Solution {
    public int solve(int[] A) {
        // long pref[]=new long[A.length];
        // pref[0]=A[0];
        // HashMap<Long,Integer> ans=new HashMap<>();
        // ans.put(pref[0],1);
        // for(int i=1;i<A.length;i++){
        //     pref[i]=A[i]+pref[i-1];
        //     if(ans.containsKey(pref[i])){
        //         return 1;
        //     }else{
        //         ans.put(pref[i],1);
        //     }
        // }
        // if(ans.containsKey(0l)){
        //     return 1;
        // }
        // return 0;

        HashSet<Long> ans=new HashSet<>();
        long sum=0;
        ans.add(sum);
        for(int i=0;i<A.length;i++){
            sum+=A[i];
            if(ans.contains(sum)){
                return 1;
            }else{
                ans.add(sum);
            }
        }
        return 0;
    }
}
