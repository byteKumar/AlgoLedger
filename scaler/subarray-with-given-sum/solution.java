public class Solution {
    public ArrayList<Integer> solve(ArrayList<Integer> A, int B) {
        long sum = 0L;
        HashMap<Long, Integer> h1 = new HashMap<>();
        h1.put(sum, -1);

        int startIndex = -1;
        int endIndex = -1;

        for(int i=0;i<A.size();i++) {
            sum += A.get(i);
            if (h1.containsKey(sum-B)) {
                startIndex = h1.get(sum-B) + 1;
                endIndex = i;
                break;
            }
            h1.put(sum, i);
        }

        ArrayList<Integer> ans = new ArrayList<>();
        if (startIndex==-1){
            ans.add(-1);
            return ans;
        }

        for(int i=startIndex;i<=endIndex;i++) {
            ans.add(A.get(i));
        }

        return ans;
    }
}
