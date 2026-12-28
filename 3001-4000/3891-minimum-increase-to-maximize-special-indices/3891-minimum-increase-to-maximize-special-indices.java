class Solution {
    public long minIncrease(int[] nums) {
        int n = nums.length;
        // dp[0] = (first, second)
        long a0 = 0, b0 = 0;          // (0, 0)
        // dp[1] = (first, second)
        long a1 = -1;
        long b1 = Math.max(Math.max(nums[0], nums[2]) + 1L - nums[1], 0L);
        
        for (int i = 2; i + 1 < n; ++i) {
            // new dp[0] = min(old dp[0], old dp[1])
            long newA0, newB0;
            if (a0 < a1 || (a0 == a1 && b0 < b1)) {
                newA0 = a0;
                newB0 = b0;
            } else {
                newA0 = a1;
                newB0 = b1;
            }
            // new dp[1] = (dp[0].first - 1, dp[0].second + ...)
            long newA1 = a0 - 1;
            long newB1 = b0 + Math.max(Math.max(nums[i - 1], nums[i + 1]) + 1L - nums[i], 0L);
            
            // update states
            a0 = newA0;
            b0 = newB0;
            a1 = newA1;
            b1 = newB1;
        }
        
        // return min(dp[0], dp[1]).second
        if (a0 < a1 || (a0 == a1 && b0 < b1)) {
            return b0;
        } else {
            return b1;
        }
    }
}