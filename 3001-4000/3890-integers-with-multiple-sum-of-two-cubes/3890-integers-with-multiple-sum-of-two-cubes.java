class Solution {
    private static final int[] GOOD;
    static {
        final int LIM = 1_000_000_000;
        int[] tmp = new int[600000];
        int m = 0;
        for (int a = 1; a <= 1000; a++) {
            int a3 = a * a * a;
            for (int b = a; b <= 1000; b++) {
                int x = a3 + b * b * b;
                if (x > LIM) break;
                tmp[m++] = x;
            }
        }
        Arrays.sort(tmp, 0, m);
        int[] g = new int[m];
        int k = 0;
        for (int i = 1; i < m; i++) {
            if (tmp[i] == tmp[i - 1] && (k == 0 || g[k - 1] != tmp[i])) g[k++] = tmp[i];
        }
        GOOD = Arrays.copyOf(g, k);
    }

    public List<Integer> findGoodIntegers(int n) {
        int lo = 0, hi = GOOD.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (GOOD[mid] <= n) lo = mid + 1; else hi = mid;
        }
        List<Integer> res = new ArrayList<>(lo);
        for (int i = 0; i < lo; i++) res.add(GOOD[i]);
        return res;
    }
}