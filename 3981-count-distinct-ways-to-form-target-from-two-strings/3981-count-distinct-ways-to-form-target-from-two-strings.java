class Solution {
    public int interleaveCharacters(String word1, String word2, String target) {
        int tl = target.length();
        int mod = 1_000_000_007;
        int wl1 = word1.length();
        int wl2 = word2.length();
        int[][] dp = new int[wl1 + 1][wl2 + 1];
        for (int i = 0; i <= wl1; i++) {
            for (int j = 0; j <= wl2; j++) {
                dp[i][j] = 1;
            }
        }
        int[][] s1 = new int[wl1 + 1][wl2 + 1];
        int[][] s2 = new int[wl1 + 1][wl2 + 1];
        int[][] nextDp = new int[wl1 + 1][wl2 + 1];
        boolean[] m1 = new boolean[wl1];
        boolean[] m2 = new boolean[wl2];
        for (int i = tl - 1; i >= 0; i--) {
            char tc = target.charAt(i);
            for (int j = 0; j < wl1; j++) {
                m1[j] = (word1.charAt(j) == tc);
            }
            for (int k = 0; k < wl2; k++) {
                m2[k] = (word2.charAt(k) == tc);
            }
            for (int k = 0; k <= wl2; k++) {
                s1[wl1][k] = 0;
            }
            for (int j = 0; j <= wl1; j++) {
                s2[j][wl2] = 0;
            }
            for (int j = wl1 - 1; j >= 0; j--) {
                if (m1[j]) {
                    int[] s1J = s1[j];
                    int[] s1Jp1 = s1[j + 1];
                    int[] dpJp1 = dp[j + 1];
                    for (int k = wl2; k >= 0; k--) {
                        int val = s1Jp1[k] + dpJp1[k];
                        val = val % mod;
                        s1J[k] = val;
                    }
                } else {
                    System.arraycopy(s1[j + 1], 0, s1[j], 0, wl2 + 1);
                }
            }
            for (int j = wl1; j >= 0; j--) {
                int[] s2J = s2[j];
                int[] s1J = s1[j];
                int[] ndpJ = nextDp[j];
                int[] dpJ = dp[j];
                for (int k = wl2 - 1; k >= 0; k--) {
                    int val = s2J[k + 1];
                    if (m2[k]) {
                        val += dpJ[k + 1];
                        val = val % mod;
                    }
                    s2J[k] = val;
                    int ndp = s1J[k] + val;
                    ndp = ndp % mod;
                    ndpJ[k] = ndp;
                }
                ndpJ[wl2] = s1J[wl2];
            }
            int[][] temp = dp;
            dp = nextDp;
            nextDp = temp;
        }
        long[] dp1 = helper(word1, target, tl, mod, wl1);
        long[] dp2 = helper(word2, target, tl, mod, wl2);
        long ans = (dp[0][0] - dp1[0] - dp2[0]) % mod;
        return (int) ans;
    }

    private long[] helper(String word1, String target, int tl, int mod, int wl1) {
        long[] ans = new long[wl1 + 1];
        for (int j = 0; j <= wl1; j++) {
            ans[j] = 1;
        }
        for (int i = tl - 1; i >= 0; i--) {
            long[] nextDp1 = new long[wl1 + 1];
            long s = 0;
            char tc = target.charAt(i);
            for (int j = wl1 - 1; j >= 0; j--) {
                if (word1.charAt(j) == tc) {
                    s += ans[j + 1];
                    s = s % mod;
                }
                nextDp1[j] = s;
            }
            ans = nextDp1;
        }
        return ans;
    }
}