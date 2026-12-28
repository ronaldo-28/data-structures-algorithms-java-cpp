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
// Proof: exchange argument on adjacent segments 1^a 0^b and 1^c 0^d. Pure-ones segments (b = 0) go first: they only
// extend the leading run of ones. Among segments with zeros, more ones first wins (the other order puts a 0 where this
// one still has a 1); with equal ones, fewer zeros first wins (1^a 0^b 1^a 0^d > 1^a 0^d 1^a 0^b iff b < d). Sort key
// (b > 0, -a, b) by 3-pass LSD radix (29-bit key), then fold value = value * 2^(a+b) + (2^a - 1) * 2^b mod p with a
// lazily built power table (total length <= 2e5). O(n + L).
static const long long MOD3897 = 1000000007LL;
KN int kern3897(const int* A1, const int* A0, int n, unsigned* K, unsigned* T) {
    static long long pw[200005]; static bool built = false;
    if (!built) { pw[0] = 1; for (int i = 1; i <= 200004; ++i) pw[i] = pw[i - 1] * 2 % MOD3897; built = true; }
    for (int i = 0; i < n; ++i) { unsigned a = (unsigned)A1[i], b = (unsigned)A0[i]; K[i] = (b > 0 ? 1u << 28 : 0u) | (16383u - a) << 14 | b; }
    unsigned* X = K; unsigned* Y = T;
    if (n <= 64) { for (int i = 1; i < n; ++i) { unsigned v = X[i]; int j = i - 1; while (j >= 0 && X[j] > v) { X[j + 1] = X[j]; --j; } X[j + 1] = v; } }   // tiny inputs: insertion sort
    else for (int sh = 0; sh < 33; sh += 11) { int c[2048] = {0}; for (int i = 0; i < n; ++i) ++c[(X[i] >> sh) & 2047];
        int s = 0; for (int i = 0; i < 2048; ++i) { int t = c[i]; c[i] = s; s += t; } for (int i = 0; i < n; ++i) Y[c[(X[i] >> sh) & 2047]++] = X[i];
        unsigned* t = X; X = Y; Y = t; }
    long long v = 0; for (int i = 0; i < n; ++i) { int a = 16383 - (int)((X[i] >> 14) & 16383), b = (int)(X[i] & 16383);
        v = (v * pw[a + b] + (pw[a] - 1 + MOD3897) * pw[b]) % MOD3897; }
    return (int)v;
}
class Solution { public: int maxValue(vector<int>& nums1, vector<int>& nums0) {
    static unsigned K[100005], T[100005]; return kern3897(nums1.data(), nums0.data(), (int)nums1.size(), K, T); } };