class Solution {
    static int[] f = new int[40001];

    public long maxAlternatingSum(int[] nums) {
        int n = nums.length, m = n >> 1, max = 0;
        for (int x : nums) {
            int v = x < 0 ? -x : x;
            f[v]++;
            if (v > max) max = v;
        }
        long ans = 0;
        int c = 0;
        for (int i = 0; i <= max; i++) {
            int count = f[i];
            if (count == 0) continue;
            f[i] = 0; 
            long sq = (long) i * i;
            if (c < m) {
                int neg = Math.min(count, m - c);
                ans -= (long) neg * sq;
                c += neg;
                count -= neg;
            }
            if (count > 0) {
                ans += (long) count * sq;
                c += count;
            }
        }
        return ans;
    }
}