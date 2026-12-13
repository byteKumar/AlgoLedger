public class Solution {
    public int solve(ArrayList<Integer> A) {
        HashMap<Integer, Integer> h1 = new HashMap<>();
        for (int i = 0; i < A.size(); i++) {
            if (h1.containsKey(A.get(i))){
                h1.put(A.get(i), h1.get(A.get(i)) + 1);
            } else {
                h1.put(A.get(i), 1);
            }
        }

        for(int x:A){
            if (h1.get(x)>1){
                return x;
            }
        }
        return -1;
    }
}
