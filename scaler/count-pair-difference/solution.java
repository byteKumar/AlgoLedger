public class Solution {
    public int solve(ArrayList<Integer> A, int B) {


        HashMap<Integer, Integer> h1 = new HashMap<>();
        int count = 0;
        int mod = 1000000007;

        for(int i=0;i<A.size();i++) {
            int a = A.get(i)-B;
            int b = A.get(i)+B;

            if (h1.containsKey(a)){
                count = (count + h1.get(a))%mod;
            }

            if (h1.containsKey(b)){
                count = (count + h1.get(b))%mod;
            }

            h1.put(A.get(i), h1.getOrDefault(A.get(i), 0) + 1);
        }

        return count;
    }
}
