public class Solution {
    public int solve(ArrayList<Integer> A, int B) {
        HashMap<Long, Integer> h1 = new HashMap<>();
        long sum = 0;
        int count = 0;
        h1.put(sum, 1);

        for(int i=0;i<A.size();i++){
            sum+=A.get(i);
            if(h1.containsKey(sum-B)){
                count += h1.get(sum-B);
            }
            h1.put(sum, h1.getOrDefault(sum, 0)+1);
        }
        return count;
    }
}
