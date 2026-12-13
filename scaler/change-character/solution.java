public class Solution {
    public int solve(String A, int B) {
        int arr[] = new int[26];
        if(A.length()==1){
            return 1;
        }
        for(int i=0;i<A.length();i++) {
            arr[A.charAt(i)-'a']++;
        }
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                if (B>arr[i]){
                    B=B-arr[i];
                    arr[i]=0;
                } else {
                    arr[i]=arr[i]-B;
                    B=0;
                }
            }
        }
        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                count++;
            }
        }
        return count;
    
    }
}

// a = 2
// b = 3
// c = 3
// d = 1
