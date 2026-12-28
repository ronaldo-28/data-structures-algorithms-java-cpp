class Solution {
    public int countValidStrings(int n, int k) {
        final long M = 1000000007L;
        return (int) (pw(26, k, M) * pw(25, n - k, M) % M);
    }
    private long pw(long b, long e, long M) {
        long r = 1;
        b %= M;
        while (e > 0) {
            if ((e & 1) == 1) r = r * b % M;
            b = b * b % M;
            e >>= 1;
        }
        return r;
    }
}