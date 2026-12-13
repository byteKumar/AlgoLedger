public class Solution {
    public int maxArr(ArrayList<Integer> A) {
        int imax = Integer.MIN_VALUE;
        int ymax = Integer.MIN_VALUE;
        int imin = Integer.MAX_VALUE;
        int ymin = Integer.MAX_VALUE;

        for(int i=0;i<A.size();i++){
            int ans = A.get(i) + i;
            imax = Math.max(imax,ans);
            imin = Math.min(imin,ans);
            ans = A.get(i) - i;
            ymax = Math.max(ymax,ans);
            ymin = Math.min(ymin,ans);
        }

        return Math.max(imax - imin,ymax - ymin);
    }
}
