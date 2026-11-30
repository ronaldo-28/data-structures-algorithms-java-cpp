class Solution {
    public long countStableSubarrays(int[] capacity) {
        int n = capacity.length;
        int size = 1;
        while (size < n * 2) size <<= 1;

        long[] k1 = new long[size];
        long[] k2 = new long[size];
        int[] val = new int[size];
        boolean[] used = new boolean[size];

        long sum = capacity[0];
        long ans = 0;

        for (int r = 2; r < n; r++) {
            int l = r - 2;

            if (l == 0) sum = capacity[0];
            else sum += capacity[l];

            long a = capacity[l];
            long b = sum;

            int pos = hash(a, b) & (size - 1);
            while (used[pos] && (k1[pos] != a || k2[pos] != b))
                pos = (pos + 1) & (size - 1);

            if (!used[pos]) {
                used[pos] = true;
                k1[pos] = a;
                k2[pos] = b;
            }
            val[pos]++;

            long x = capacity[r];
            long y = sum + capacity[l + 1] + capacity[l + 2] - capacity[r];

            // y = pref[r - 1] - capacity[r]
            long pref = sum;
            for (int i = l + 1; i < r; i++) pref += capacity[i];
            y = pref - capacity[r];

            pos = hash(x, y) & (size - 1);
            while (used[pos] && (k1[pos] != x || k2[pos] != y))
                pos = (pos + 1) & (size - 1);

            if (used[pos])
                ans += val[pos];
        }

        return ans;
    }

    private int hash(long a, long b) {
        long x = a * 0x9E3779B97F4A7C15L + b;
        x ^= x >>> 30;
        x *= 0xBF58476D1CE4E5B9L;
        x ^= x >>> 27;
        x *= 0x94D049BB133111EBL;
        x ^= x >>> 31;
        return (int)(x ^ (x >>> 32));
    }
}