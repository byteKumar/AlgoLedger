public class Solution {
    public int solve(int[] A)
    {
        HashMap<Integer,Integer> hs=new HashMap<>();
        int frequency=0;
        int N=A.length;
        for(int i=0;i<N;i++){
            if(hs.containsKey(A[i]))
            {
                frequency=hs.get(A[i]);
                hs.put(A[i],frequency+1);
            }
            else
            {
                hs.put(A[i],1);
            }
        }
        int count=0;
           for(int i=0;i<N;i++)
           {
               if (hs.get(A[i])==1)
                    count++;
           }
           return count;
    }
}
