public class Solution {
    public int[] solve(int[] A, int[] B) {
        ArrayList<Integer> ans=new ArrayList<>();
        HashMap<Integer,Integer> ans2=new HashMap<>();

        for(int i=0;i<B.length;i++){
            if(ans2.containsKey(B[i])){
                ans2.put(B[i],ans2.get(B[i])+1);
            }else{
                ans2.put(B[i],1);
            }
        }
        
        for(int i=0;i<A.length;i++){
            if(ans2.containsKey(A[i])){
                ans.add(A[i]);
                ans2.put(A[i],ans2.get(A[i])-1);
                if(ans2.get(A[i])==0){
                    ans2.remove(A[i]);
                }
            }
        }
        int answer[]=new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            answer[i]=ans.get(i);
        }

        return answer;
    }
}



// ArrayList<Integer> ans = new ArrayList<Integer>();
//         for(int k: a.keySet()){
//             if(b.containsKey(k)){
//                 for(int i = 0; i < Math.min(a.get(k), b.get(k)); ++i){
//                     ans.add(k);
//                 }
//             }
//         }
//         return ans;
