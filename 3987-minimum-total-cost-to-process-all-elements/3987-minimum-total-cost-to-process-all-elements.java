class Solution {
    public int minimumCost(int[] nums, int k) {
        final long mod = 1_000_000_007L;
        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long operations = (total - 1) / k;
        long first = operations;
        long second = operations + 1;

        // Divide the even factor before multiplying to avoid overflow.
        if (first % 2 == 0) {
            first /= 2;
        } else {
            second /= 2;
        }

        return (int) ((first % mod) * (second % mod) % mod);
    }
}