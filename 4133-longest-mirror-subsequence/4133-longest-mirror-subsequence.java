class Solution {
        public int longestMirrorSubsequence(int[] A) {
        int n = A.length, mi = A[0], lim = 0;
        for (int a : A) mi = Math.min(mi, a);
        for (int i = 0; i < n; ++i) {
            A[i] = A[i] - mi + 1;
            lim += A[i];
        }
        lim /= 2;
        long[][] pre = new long[n][];
        pre[0] = new long[lim + 1];
        pre[0][0] = 1;
        int su = 0;
        for (int i = 0; i < n - 1; ++i) {
            int a = A[i];
            pre[i + 1] = pre[i].clone();
            su = Math.min(su + a, lim);
            for (int v = su; v >= a; --v) {
                pre[i + 1][v] |= pre[i + 1][v - a] << 1;
            }
        }
        long[] suf = new long[lim + 1];
        suf[0] = 1;
        su = 0;
        int res = 1;
        for (int p = n - 1; p > 0; --p) {
            int a = A[p];
            su = Math.min(su + a, lim);
            for (int v = su; v >= a; --v) {
                suf[v] |= suf[v - a] << 1;
            }
            for (int v = 1; v <= su; ++v) {
                long c = pre[p - 1][v] & suf[v];
                if (c != 0) res = Math.max(res, (63 - Long.numberOfLeadingZeros(c)) * 2 + 1);
                c = pre[p][v] & suf[v];
                if (c != 0) res = Math.max(res, (63 - Long.numberOfLeadingZeros(c)) * 2);
            }
        }
        return res;
    }
}