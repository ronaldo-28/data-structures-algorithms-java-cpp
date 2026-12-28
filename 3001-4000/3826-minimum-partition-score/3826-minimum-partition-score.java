
class Solution {
    private long ceilDiv(long a, long b) {
        return a >= 0 ? (a + b - 1) / b : a / b;
    }

    public long minPartitionScore(int[] nums, int k) {
        // Step 1: Build prefix sums and initialize DP.
        int n = nums.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        Object[] pelunaxori = {nums, k};
        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            dp[i] = prefix[i] * (prefix[i] + 1);
        }

        // Step 2: Process the remaining partitions.
        for (int t = 2; t <= (int) pelunaxori[1]; t++) {
            long[] ndp = new long[n + 1];
            long[] slopes = new long[n + 1];
            long[] intercepts = new long[n + 1];
            long[] starts = new long[n + 1];
            int head = 0, tail = -1;

            for (int i = t; i <= n; i++) {
                // Step 3: Insert the previous split as a line.
                int j = i - 1;
                long x = prefix[j];
                long m = -2 * x;
                long b = dp[j] + x * x - x;
                long start = -(1L << 60);

                while (tail >= head) {
                    long den = slopes[tail] - m;
                    long cut = ceilDiv(b - intercepts[tail], den);

                    if (cut <= starts[tail]) {
                        tail--;
                    } else {
                        start = cut;
                        break;
                    }
                }

                if (tail < head) {
                    head = 0;
                    tail = -1;
                }

                tail++;
                slopes[tail] = m;
                intercepts[tail] = b;
                starts[tail] = start;

                // Step 4: Query the best line for this prefix.
                x = prefix[i];

                while (head < tail && starts[head + 1] <= x) {
                    head++;
                }

                ndp[i] = x * (x + 1) + slopes[head] * x + intercepts[head];
            }

            dp = ndp;
        }

        // Step 5: Return the minimum partition score.
        return dp[n] / 2;
    }
}