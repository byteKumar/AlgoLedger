public class Solution {
    public int solve(ArrayList<String> A, String B) {
        HashMap<Character,Integer> h1=new HashMap<>();

        int count=0;

        for(int i=0;i<B.length();i++){
            h1.put(B.charAt(i),count++);
        }

        if (A.size()==1){
            return 1;
        }

        int count1 = h1.get(A.get(0).charAt(0));

        for(int i=1;i<A.size();i++){
            if(A.get(i).charAt(0)==A.get(i-1).charAt(0)){
                String aa=A.get(i);
                String bb=A.get(i-1);
                int minL = Math.min(aa.length(),bb.length());
                int k=0;
                int cc=0;
                while(k<minL){
                    if(h1.get(bb.charAt(k)) < h1.get(aa.charAt(k))){
                        cc=2;
                        break;
                    }
                    else if (h1.get(bb.charAt(k)) == h1.get(aa.charAt(k))) {
                        cc=1;
                        k++;
                        continue;
                    } 
                    else {
                        return 0;
                    }
                }
                if (cc==1){
                    if(aa.length()<bb.length()){
                        return 0;
                    }
                }
            } else {
                if(h1.get(A.get(i).charAt(0))<count1){
                    return 0;
                } else {
                    count1 = h1.get(A.get(i).charAt(0));
                }
            }
        }
        return 1;
    }
}
