public class Solution {
    public ArrayList<Integer> dNums(ArrayList<Integer> A, int B) {
        HashMap<Integer, Integer> h1 = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<B;i++){
            h1.put(A.get(i), h1.getOrDefault(A.get(i), 0) + 1);
        }

        ans.add(h1.size());

        int start = B;
        int end = A.size();

        while(start<end){
            if(h1.get(A.get(start-B))> 1){
                h1.put(A.get(start-B), h1.get(A.get(start-B)) - 1);
            } else {
                h1.remove(A.get(start-B));
            }
            h1.put(A.get(start), h1.getOrDefault(A.get(start), 0) + 1);
            ans.add(h1.size());
            start++;
        }

        return ans;
    }
}
