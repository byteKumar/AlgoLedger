public class Solution {
    public ArrayList<Integer> plusOne(ArrayList<Integer> A) {
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=A.size()-1;i>=0;i--){
            ans.add(A.get(i));
        }

        int carry=0;
        for(int i=0;i<A.size();i++){
            if(ans.get(i)+1>9){
                ans.set(i,0);
                carry=1;
            } else {
                if(carry==0){
                    ans.set(i,ans.get(i)+1);
                    break;
                } else {
                    ans.set(i,ans.get(i)+carry);
                    carry=0;
                    break;
                }
            }
        }
        if(carry==1){
            ans.add(1);
        }
        ArrayList<Integer> ans2 = new ArrayList<>();
        int task = 0;
        for(int i=ans.size()-1;i>=0;i--){
            if(ans.get(i)==0 && task == 0){
                continue;
            } else {
                ans2.add(ans.get(i));
                task=1;
            }
        }
        return ans2;

    }
}
