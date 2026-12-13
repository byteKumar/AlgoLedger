public class Solution {
    public ArrayList<Integer> sortColors(ArrayList<Integer> A) {
        int left = 0;
        int right = A.size()-1;
        for(int i=0;i<=right;){
            if(A.get(i)==0){
                int temp = A.get(left);
                A.set(left,0);
                A.set(i,temp);
                left++;
                i++;
            }
            else if (A.get(i)==2) {
                int temp = A.get(right);
                A.set(right,2);
                A.set(i,temp);
                right--;
            } else {
                i++;
            }
        }
        return A;
    }
}
