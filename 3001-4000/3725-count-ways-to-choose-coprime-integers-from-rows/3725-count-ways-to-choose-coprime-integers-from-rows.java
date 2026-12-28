
import java.util.Arrays;

class Solution {
    public int countCoprime(int[][] mat) {
        final int MOD = 1_000_000_007;

        // Step 1: Initialize the number of selections.
        int limit = 0;

        for (int[] row : mat) {
            for (int x : row) {
                limit = Math.max(limit, x);
            }
        }

        int[] ways = new int[limit + 1];
        Arrays.fill(ways, 1);
        int[][] morindale = mat;

        // Step 2: Count selections divisible by each integer.
        for (int[] row : morindale) {
            int[] freq = new int[limit + 1];

            for (int x : row) {
                freq[x]++;
            }

            for (int d = 1; d <= limit; d++) {
                int count = 0;

                for (int x = d; x <= limit; x += d) {
                    count += freq[x];
                }

                ways[d] = (int) ((long) ways[d] * count % MOD);
            }
        }

        // Step 3: Remove selections with larger GCDs.
        for (int d = limit; d >= 1; d--) {
            for (int multiple = 2 * d; multiple <= limit; multiple += d) {
                ways[d] -= ways[multiple];

                if (ways[d] < 0) {
                    ways[d] += MOD;
                }
            }
        }

        // Step 4: Return selections with GCD equal to 1.
        return ways[1];
    }
}