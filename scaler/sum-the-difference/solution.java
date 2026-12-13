public class Solution {
    public int solve(ArrayList<Integer> A) {
        Collections.sort(A);
        
        int mod = 1000000007;
        long _sum1 = 0;
        long _sum2 = 0;

        for(int i=0;i<A.size();i++){
            int var = A.get(i);

            _sum1 += (var * pow(2,A.size() -i -1,mod))%mod;
            _sum1 %= mod; 

            _sum2 += (var * pow(2,i,mod))%mod;
            _sum2 %= mod;
        }

        long ans = (_sum2 - _sum1 + mod)%mod;

        return (int) ans;
    }

    public long pow(long x,int y, int k) {
        long result = 1;
        while(y>0) {
            if(y%2 == 1) {
                result = (result * x) % k;
                y--;
            }

            x = (x * x) % k;
            y >>= 1;
        }
        return result;
    }
}
