public class Solution {
    public int solve(ArrayList<Integer> A) {




        HashMap<Long, Integer> h1 = new HashMap<>();
        long sum = 0;
        h1.put(0L, -1);
        long finalAns = 0;

        for(int i=0;i<A.size();i++) {
            sum += A.get(i);
            if(h1.containsKey(sum)) {
                int max= i - h1.get(sum);
                if (max>finalAns){
                    finalAns=max;
                }
            } else {
                h1.put(sum, i);
            }
        }

        return (int)finalAns;
    }
}
