class Solution {
    public long minCost(String s, int[] cost) {
        long totalCost = 0;
        long[] keepCost = new long[26];

        for (int i = 0; i < s.length(); i++) {
            long c = cost[i];
            totalCost += c;
            keepCost[s.charAt(i) - 'a'] += c;
        }

        long maxKeep = 0;
        for (long val : keepCost) {
            if (val > maxKeep) {
                maxKeep = val;
            }
        }

        return totalCost - maxKeep;
    }
}