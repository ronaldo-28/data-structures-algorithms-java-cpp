import java.util.*;

class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        int n = s.length();
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, n);
        Arrays.fill(last, -1);

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            if (first[c] == n) first[c] = i;
            last[c] = i;
        }

        int[][] memo = new int[26][26];
        for (int[] row : memo) Arrays.fill(row, -2);

        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int c1 = queries[q].charAt(0) - 'a';
            int c2 = queries[q].charAt(1) - 'a';

            if (memo[c1][c2] == -2) {
                int lo = 0, hi = n - 2, res = -1;
                while (lo <= hi) {
                    int mid = (lo + hi) >>> 1;
                    int left = 0, right = 0;
                    for (int c = c1; c <= c2; c++) {
                        if (first[c] <= mid) left++;
                        if (last[c] > mid) right++;
                    }
                    if (left >= right) {
                        if (left == right) res = mid;
                        hi = mid - 1;
                    } else {
                        lo = mid + 1;
                    }
                }
                memo[c1][c2] = res;
            }
            ans[q] = memo[c1][c2];
        }
        return ans;
    }
}