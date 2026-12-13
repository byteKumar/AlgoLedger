public class Solution {
    public ArrayList<Integer> solve(ArrayList<Integer> A, ArrayList<Integer> B) {
        ArrayList<Integer> ans = new ArrayList<>();

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<A.size();i++){
            if (map.containsKey(A.get(i))){
                map.put(A.get(i), map.get(A.get(i)) + 1);
            } else {
                map.put(A.get(i), 1);
            }
        }

        for(int i=0;i<B.size();i++) {
            if (map.containsKey(B.get(i))){
                ans.add(map.get(B.get(i)));
            } else {
                ans.add(0);
            }
        }
        return ans;
    }
}
