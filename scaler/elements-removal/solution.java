public class Solution {
    public int solve(ArrayList<Integer> A) {
        int sum = 0;
        for(int i=0;i<A.size();i++) {
            sum+=A.get(i);
        }

        Collections.sort(A, Collections.reverseOrder());
        int finalAns = sum;
        for(int i=0;i<A.size();i++) {
            sum = sum - A.get(i);
            finalAns = finalAns + sum;
        }
        return finalAns;
    }
}
