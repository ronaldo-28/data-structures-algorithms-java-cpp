class Solution {
    public int countGoodArrays(int[] A) {
        int MOD = 1_000_000_007;
        long[] dp = new long[A[0] + 2];
        Arrays.fill(dp, 1, A[0] + 1, 1);
        for (int i = 1; i < A.length; i++) {
            int m = A[i];
            if (m >= dp.length - 1) {
                m = dp.length - 1;
                dp = Arrays.copyOf(dp, dp.length + 1);
            }
            long[] dp2 = new long[m + 2];
            for (int j = 1; j <= m; j++) {
                dp2[j] = (dp[j - 1] + dp[j] + dp[j + 1]) % MOD;
            }
            dp = dp2;
        }
        long res = 0;
        for (long v : dp) {
            res = (res + v) % MOD;
        }
        return (int) res;
    }
}