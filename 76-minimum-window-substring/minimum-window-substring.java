class Solution {
    public String minWindow(String s, String t) {
        int length = 0;
        int minl = Integer.MAX_VALUE;
        int[] map = new int[256];
        for(int i=0;i<t.length();i++){
            map[t.charAt(i)-'A']++;
        }
        int l = 0;
        int r = 0;
        int count = 0;
        int starti = -1;
        while(r<s.length()){
            if(map[s.charAt(r) - 'A'] > 0){
                count++; 
            }
            map[s.charAt(r) - 'A']--;

            while(count==t.length()){
                if(r-l+1 < minl){
                    minl = r - l + 1;
                    starti = l;
                }

                map[s.charAt(l)-'A']++;
                if(map[s.charAt(l)-'A']>0){
                    count--;
                }
                l++;
            }
            r++;
        }
        return starti == -1 ? "" : s.substring(starti, starti + minl);
    }
}
