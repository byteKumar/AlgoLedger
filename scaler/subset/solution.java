public class Solution {
    public boolean checkbit(int i,int j) {
        return (i & (1 << j)) != 0;
    }
    public ArrayList<ArrayList<Integer>> subsets(ArrayList<Integer> A) {
        int maxSubset = 1<<A.size();
        Collections.sort(A);
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int i=0;i<maxSubset;i++){
            ArrayList<Integer> ans1 = new ArrayList<>();
            for(int j=0;j<A.size();j++){
                if(checkbit(i,j)){
                    ans1.add(A.get(j));
                }
            }
            ans.add(ans1);
        }

        ans.sort(new Comparator<ArrayList<Integer>>() {
            public int compare(ArrayList<Integer> a, ArrayList<Integer> b) {
                int n = Math.min(a.size(), b.size());
                for (int i = 0; i < n; i++) {
                    if (!a.get(i).equals(b.get(i))) {
                        return a.get(i) - b.get(i);
                    }
                }
                return a.size() - b.size();
            }
        });
        return ans;
    }
}
