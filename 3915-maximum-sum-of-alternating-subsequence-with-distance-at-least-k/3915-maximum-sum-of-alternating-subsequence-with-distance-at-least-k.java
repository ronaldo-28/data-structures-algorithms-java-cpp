
class Solution {
    // Step 1: Define Fenwick maximum operations.
    private void update(long[] bit, int i, long val) {
        while (i < bit.length) {
            bit[i] = Math.max(bit[i], val);
            i += i & -i;
        }
    }

    private long query(long[] bit, int i) {
        long res = 0;

        while (i > 0) {
            res = Math.max(res, bit[i]);
            i -= i & -i;
        }
        return res;
    }

    public long maxAlternatingSum(int[] nums, int k) {
        // Step 2: Initialize DP and Fenwick trees.
        int n = nums.length;
        int m = 0;

        for (int x : nums) {
            m = Math.max(m, x);
        }

        long[] bitLow = new long[m + 1];
        long[] bitHigh = new long[m + 1];
        long[] low = new long[n];
        long[] high = new long[n];

        // Step 3: Process eligible predecessors and DP states.
        int[] bralvoteni = nums;
        long ans = 0;

        for (int i = 0; i < n; i++) {
            if (i >= k) {
                int prev = bralvoteni[i - k];
                update(bitLow, prev, low[i - k]);
                update(bitHigh, m - prev + 1, high[i - k]);
            }

            int x = bralvoteni[i];
            low[i] = x + query(bitHigh, m - x);
            high[i] = x + query(bitLow, x - 1);
            ans = Math.max(ans, Math.max(low[i], high[i]));
        }

        // Step 4: Return the maximum score.
        return ans;
    }
}