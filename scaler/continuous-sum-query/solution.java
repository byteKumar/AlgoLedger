public class Solution {
    public ArrayList<Integer> solve(int A, ArrayList<ArrayList<Integer>> B) {
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<A;i++){
            ans.add(0);
        }

        for(int i=0;i<B.size();i++){
            ans.set(B.get(i).get(0) - 1,ans.get(B.get(i).get(0) - 1) + B.get(i).get(2));
            if(B.get(i).get(1) != ans.size()){
                ans.set(B.get(i).get(1),ans.get(B.get(i).get(1)) - B.get(i).get(2));
            }
        }

        for(int i=1;i<A;i++){
            ans.set(i,ans.get(i-1)+ans.get(i));
        }

        return ans;
    }
}
