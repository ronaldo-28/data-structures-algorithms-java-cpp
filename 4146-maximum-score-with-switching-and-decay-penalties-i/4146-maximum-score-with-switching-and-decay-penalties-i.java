class Solution {
    public long maxScore(int[][] events, int[][] cost, int[] decay) {
        int n = events.length;
        long[][] dp = new long[3][n];
        long[] best = new long[3];
        for (int s = 0; s < 3; s++) {
            dp[s][0] = best[s] = events[0][s];
        }
        for (int i = 1; i < n; i++) {
            long[] nb = new long[3];
            for (int s = 0; s < 3; s++) {
                int p1 = (s + 1) % 3, p2 = (s + 2) % 3;
                long v = events[i][s], d = decay[s];
                long sw = Math.max(best[p1] - cost[p1][s], best[p2] - cost[p2][s]) + v;
                nb[s] = sw;
                for (int k = i; k >= 1; k--) {
                    dp[s][k] = dp[s][k - 1] + v - d * k;
                    nb[s] = Math.max(nb[s], dp[s][k]);
                }
                dp[s][0] = sw;
            }
            best = nb;
        }
        long res = Math.max(best[0], Math.max(best[1], best[2]));
        return res;
    }
}