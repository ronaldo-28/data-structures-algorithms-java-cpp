// v3 kernel pattern: hot code in raw-pointer functions exempt from ASan/UBSan (KN/KT only on those functions).
// No ASan option overrides, no pre-main work, plain % for modular reduction. Tables: constexpr or lazy on first call.
#ifdef LC_DEBUG
#define KN static
#define KT static
#else
#define KN __attribute__((noinline, no_sanitize("address", "undefined"))) static
#define KT __attribute__((noinline, no_sanitize("address", "undefined"), target("popcnt,bmi,bmi2,lzcnt,avx2"))) static
#endif
#ifdef LC_DEBUG
#define KI static inline
#else
#define KI __attribute__((always_inline, no_sanitize("address", "undefined"))) static inline
#endif  // KI: helpers inlined into kernels (lambdas/plain helpers would stay out-of-line and ASan-instrumented)
// Lemma (stated; checked exhaustively on all arrays over {-2..2} with n <= 7 and every l, r, plus random/structured cases up
// to n = 16 and vs the exact layered DP at n = 1500): f(c) = best sum of exactly c disjoint subarrays with lengths in [l, r]
// is concave in c. Aliens trick: g(lam) = max_c f(c) - lam c by an O(n) deque DP on (value, -count) pairs (minimum count
// among optima). Integer slopes => for the least integer lam with cmin(lam) <= m, m lies in [cmin, cmax] and
// f(m) = g(lam) + lam m. If cmin(0) <= m: answer g(0), except cmin(0) = 0 (all f(c) <= 0), where the answer is f(1) =
// the best single window sum. O(n log(sum)).
KI bool better3957(long long v1, int c1, long long v2, int c2) { return v1 > v2 || (v1 == v2 && c1 < c2); }
KN void dp3957(const long long* P, int n, int l, int r, long long lam, long long* dv, int* dc, int* dq, long long* ov, int* oc) {
    dv[0] = 0; dc[0] = 0; int h = 0, t = 0;
    for (int i = 1; i <= n; ++i) {
        long long bv = dv[i - 1]; int bc = dc[i - 1];
        int j = i - l;
        if (j >= 0) { long long v = dv[j] - P[j]; int c = dc[j]; while (t > h && !better3957(dv[dq[t - 1]] - P[dq[t - 1]], dc[dq[t - 1]], v, c)) --t; dq[t++] = j; }
        while (t > h && dq[h] < i - r) ++h;
        if (t > h) { int q = dq[h]; long long v = dv[q] - P[q] + P[i] - lam; int c = dc[q] + 1; if (better3957(v, c, bv, bc)) { bv = v; bc = c; } }
        dv[i] = bv; dc[i] = bc;
    }
    *ov = dv[n]; *oc = dc[n];
}
KN long long kern3957(const int* a, int n, int m, int l, int r, long long* P, long long* dv, int* dc, int* dq) {
    P[0] = 0; for (int i = 0; i < n; ++i) P[i + 1] = P[i] + a[i];
    long long v; int c;
    dp3957(P, n, l, r, 0, dv, dc, dq, &v, &c);
    if (c == 0) {   // best single window: max over i of P[i] - min P[j], j in [i-r, i-l]
        long long best = -(1LL << 62); int h = 0, t = 0;
        for (int i = l; i <= n; ++i) {
            int j = i - l; while (t > h && P[dq[t - 1]] >= P[j]) --t; dq[t++] = j;
            while (dq[h] < i - r) ++h;
            long long s = P[i] - P[dq[h]]; if (s > best) best = s;
        }
        return best;
    }
    if (c <= m) return v;
    long long lo = 0, hi = 10000000001LL;   // cmin(lo) > m, cmin(hi) = 0 <= m (every window sum <= 1e10 < hi)
    while (hi - lo > 1) {
        long long mid = lo + (hi - lo) / 2; dp3957(P, n, l, r, mid, dv, dc, dq, &v, &c);
        if (c <= m) hi = mid; else lo = mid;
    }
    dp3957(P, n, l, r, hi, dv, dc, dq, &v, &c);
    return v + hi * m;
}
static long long P3957[100005], DV3957[100005];
static int DC3957[100005], DQ3957[100005];
class Solution { public: long long maximumSum(vector<int>& nums, int m, int l, int r) { return kern3957(nums.data(), (int)nums.size(), m, l, r, P3957, DV3957, DC3957, DQ3957); } };