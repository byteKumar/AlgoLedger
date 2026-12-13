public class Solution {
    public int solve(ArrayList<Integer> A, int B) {
        HashMap<Integer, Integer> h1 = new HashMap<>();

        int count = 0;
        for(int i=0;i<A.size();i++) {
            if (h1.containsKey(A.get(i)^B)){
                count++;
            }
            h1.put(A.get(i), 1);
        }
        return count;
    }
}
