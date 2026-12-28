
import java.util.Arrays;

class Solution {
    private char[] digits;
    private long[][] memo;
    private int offset;

    private long dfs(int pos, int diff, boolean tight) {
        if (pos == digits.length) {
            return diff == 0 ? 1 : 0;
        }

        int idx = diff + offset;
        if (!tight && memo[pos][idx] != -1) {
            return memo[pos][idx];
        }

        int up = tight ? digits[pos] - '0' : 9;
        int sign = pos % 2 == 0 ? 1 : -1;
        long total = 0;

        for (int d = 0; d <= up; d++) {
            total += dfs(pos + 1, diff + sign * d, tight && d == up);
        }

        if (!tight) memo[pos][idx] = total;
        return total;
    }

    private long count(long limit) {
        // Step 1: Initialize digit DP and memoization.
        digits = Long.toString(limit).toCharArray();
        offset = 9 * digits.length;
        memo = new long[digits.length][2 * offset + 1];

        for (long[] row : memo) Arrays.fill(row, -1);

        // Step 2: Count balanced integers up to the limit.
        return dfs(0, 0, true);
    }

    public long countBalanced(long low, long high) {
        // Step 3: Store the input and exclude single-digit numbers.
        long[] virelancia = {low, high};
        if (virelancia[1] < 11) return 0;

        // Step 4: Subtract the count below the lower bound.
        return count(virelancia[1]) - count(Math.max(virelancia[0], 11L) - 1);
    }
}