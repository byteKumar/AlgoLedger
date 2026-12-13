public class Solution {
    public int factor(int a) {
        int factors = 0;
        for(int i=1;i*i<=a;i++){
            if(a%i==0){
                factors+=2;
                if (i*i==a){
                    factors--;
                }
            }
        }
        return factors;
    }
    public ArrayList<Integer> solve(ArrayList<Integer> A) {
        Collections.sort(A, new Comparator<Integer>(){
            public int compare(Integer a, Integer b) {
                int first = factor(a);
                int second = factor(b);
                if(first>second){
                    return 1;
                } else if (first==second && a>b) {
                    return 1;
                } else {
                    return -1;
                }
            }
        });
        return A;
    }
}
