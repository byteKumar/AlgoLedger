public class Solution {
    public int colorful(int A) {
        HashMap<Integer, Integer> h1 = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();

        while(A>0) {
            int a = A%10;
            ans.add(a);
            A=A/10;
        }

        Collections.reverse(ans);

        for(int i=0;i<ans.size();i++) {
            int initial = ans.get(i);
            h1.put(initial, h1.getOrDefault(initial,0) + 1);
            for(int j=i+1;j<ans.size();j++) {
                initial = initial * ans.get(j);
                h1.put(initial, h1.getOrDefault(initial, 0)+1);
            }
        }

        for(int x:h1.values()){
            if (x>1){
                return 0;
            }
        }

        return 1;
    }
}
