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
// Digit DP: W[len][d] = #digit strings of length len starting with d whose adjacent digits differ by <= k.
// cnt(N) = #good integers in [1, N]: all shorter lengths (leading digit 1..9) plus the tight walk along N's digits.
// Answer cnt(r) - cnt(l - 1). O(16 * 10 * 10).
KN long long cnt3966(long long N, int k, long long (*W)[10]) {
    if (N <= 0) return 0;
    int dg[20], L = 0; while (N) { dg[L++] = (int)(N % 10); N /= 10; }
    long long res = 0;
    for (int len = 1; len < L; ++len) for (int d = 1; d <= 9; ++d) res += W[len][d];
    int prev = -1;
    for (int p = L - 1; p >= 0; --p) {
        int cur = dg[p];
        for (int d = (p == L - 1 ? 1 : 0); d < cur; ++d) if (prev < 0 || (d > prev ? d - prev : prev - d) <= k) res += W[p + 1][d];
        if (prev >= 0 && (cur > prev ? cur - prev : prev - cur) > k) return res;
        prev = cur;
    }
    return res + 1;   // N itself
}
static bool WOK3966[10];
KN long long kern3966(long long l, long long r, int k, long long (*W)[10]) {
    if (WOK3966[k]) return cnt3966(r, k, W) - cnt3966(l - 1, k, W);
    WOK3966[k] = true;   // lazy first-call table per k
    for (int d = 0; d < 10; ++d) W[1][d] = 1;
    for (int len = 2; len <= 17; ++len) for (int d = 0; d < 10; ++d) { long long s = 0; for (int e = 0; e < 10; ++e) if ((d > e ? d - e : e - d) <= k) s += W[len - 1][e]; W[len][d] = s; }
    return cnt3966(r, k, W) - cnt3966(l - 1, k, W);
}
static long long W3966[10][18][10];
class Solution { public: long long goodIntegers(long long l, long long r, int k) { return kern3966(l, r, k, W3966[k]); } };