public class Solution {
    public int solve(int A, ArrayList<Integer> B) {
        HashMap<Integer, Integer> ans = new HashMap<>();

        for(int i=0;i<B.size();i++){
            int sum = A - B.get(i);
            if(ans.containsKey(sum)){
                return 1;
            } else {
                ans.put(B.get(i), 1);
            }
        }
        return 0;
    }
}
