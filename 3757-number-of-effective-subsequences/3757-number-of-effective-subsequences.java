class Solution {
    public int countEffective(int[] nums) {
        return sln1(nums);
    }

    static int mod = 1_000_000_007;

    private int sln1(int[] nums){
        //https://leetcode.cn/problems/number-of-effective-subsequences/solutions/3839695/zheng-nan-ze-fan-rong-chi-yuan-li-sos-dp-abir/
        int n = nums.length;
        int or = nums[0], and = nums[0];
        for(int i: nums){
            or |= i;
            and &= i;
        }
        if(and == or) return 1;
        int w = 32 - Integer.numberOfLeadingZeros(or);
        int m= 1<<w;
        int[] f = new int[m];
        for(int i: nums) f[i]++;
        for(int i =0;i<w;i++){
            for(int j = 0;j<m;j++){
                j |= 1<<i;
                f[j] += f[j-(1<<i)];
            }
        }

        long[] pow2 = new long[n+1];
        pow2[0]=1;
        for(int i=1;i<=n;i++) pow2[i] = pow2[i-1]*2%mod;
        long ans = pow2[n]; 
        int sub = or;
        do {
            int sign = Integer.bitCount(or ^ sub) % 2 > 0 ? -1 : 1;
            ans -= sign * pow2[f[sub]];
            sub = (sub - 1) & or;
        } while (sub != or);
        return (int) ((ans % mod + mod) % mod);
    }
}