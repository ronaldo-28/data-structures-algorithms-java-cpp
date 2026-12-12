class Solution {
    private static final int BITS = 15;
    private static final int LEAF = 1 << BITS;

    public int maxXor(int[] nums, int k) {
        int n = nums.length;
        int[] minQueue = new int[n];
        int[] maxQueue = new int[n];
        int[] prefix = new int[n + 1];
        int[] counts = new int[2 * LEAF];
        int minHead = 0, minTail = 0, maxHead = 0, maxTail = 0;
        int left = 0, best = 0;

        for (int right = 0; right < n; right++) {
            int value = nums[right];
            prefix[right + 1] = prefix[right] ^ value;
            update(counts, prefix[right], 1);

            while (minTail > minHead && nums[minQueue[minTail - 1]] >= value) {
                minTail--;
            }
            minQueue[minTail++] = right;
            while (maxTail > maxHead && nums[maxQueue[maxTail - 1]] <= value) {
                maxTail--;
            }
            maxQueue[maxTail++] = right;

            while (nums[maxQueue[maxHead]] - nums[minQueue[minHead]] > k) {
                if (minQueue[minHead] == left) {
                    minHead++;
                }
                if (maxQueue[maxHead] == left) {
                    maxHead++;
                }
                update(counts, prefix[left], -1);
                left++;
            }

            best = Math.max(best, maxWith(counts, prefix[right + 1]));
        }
        return best;
    }

    private void update(int[] counts, int value, int delta) {
        for (int node = LEAF + value; node > 0; node >>= 1) {
            counts[node] += delta;
        }
    }

    private int maxWith(int[] counts, int value) {
        int node = 1;
        for (int bit = BITS - 1; bit >= 0; bit--) {
            int same = 2 * node + ((value >> bit) & 1);
            int opposite = same ^ 1;
            node = counts[opposite] > 0 ? opposite : same;
        }
        return (node - LEAF) ^ value;
    }
}