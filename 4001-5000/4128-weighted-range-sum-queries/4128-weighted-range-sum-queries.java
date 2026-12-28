class Solution {
    public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {
        int n = nums.length;

        long[] bitSum = new long[n + 1];
        long[] bitWeighted = new long[n + 1];

        for (int i = 0; i < n; i++) {
            add(bitSum, i, nums[i], n);
            add(bitWeighted, i, 1L * i * nums[i], n);
        }

        List<Long> ans = new ArrayList<>();

        for (int[] q : queries) {
            if (q[0] == 1) {
                int idx = q[1];
                long val = q[2];
                long delta = val - nums[idx];

                nums[idx] = (int) val;

                add(bitSum, idx, delta, n);
                add(bitWeighted, idx, delta * idx, n);
            } else {
                int l = q[1];
                int r = q[2];

                long sum = rangeQuery(bitSum, l, r);
                long weighted = rangeQuery(bitWeighted, l, r);

                ans.add(weighted - 1L * (l - 1) * sum);
            }
        }

        return ans;
    }

    private void add(long[] bit, int idx, long val, int n) {
        for (idx++; idx <= n; idx += idx & -idx)
            bit[idx] += val;
    }

    private long query(long[] bit, int idx) {
        long res = 0;

        for (idx++; idx > 0; idx -= idx & -idx)
            res += bit[idx];

        return res;
    }

    private long rangeQuery(long[] bit, int l, int r) {
        return query(bit, r) - (l > 0 ? query(bit, l - 1) : 0);
    }
}