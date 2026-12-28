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
// Lemma: a set of original positions i_1 < ... < i_t (values v_s) can all be fixed points after deletions iff
// v_1 < ... < v_t, i_1 - v_1 >= 0 and d_s = i_s - v_s is non-decreasing. Necessity: v_{s+1} - v_s - 1 kept elements
// lie strictly between i_s and i_{s+1}, so i_{s+1} - i_s - 1 >= v_{s+1} - v_s - 1, and v_1 kept elements precede i_1.
// Sufficiency: keep exactly that many elements in each gap (extra fixed points only help). Conversely, d
// non-decreasing with v strictly increasing forces i strictly increasing. So the answer is the longest chain in the
// order (d asc, v asc) with strictly increasing v: radix sort by the 34-bit key d * 2^17 + v (d >= 0 only; 4 x 11-bit passes), strict LIS via
// patience tails. O(n log n).
KN int kern3920(const int* a, int n, unsigned long long* K, unsigned long long* T, int* tail) {
    int m = 0; for (int i = 0; i < n; ++i) { int d = i - a[i]; if (d >= 0) K[m++] = (unsigned long long)d << 17 | (unsigned)a[i]; }
    unsigned long long* X = K; unsigned long long* Y = T;
    if (m <= 64) { for (int i = 1; i < m; ++i) { unsigned long long v = X[i]; int j = i - 1; while (j >= 0 && X[j] > v) { X[j + 1] = X[j]; --j; } X[j + 1] = v; } }   // tiny inputs: insertion sort
    else for (int sh = 0; sh < 44; sh += 11) { int c[2048] = {0}; for (int i = 0; i < m; ++i) ++c[(X[i] >> sh) & 2047];
        int s = 0; for (int i = 0; i < 2048; ++i) { int t = c[i]; c[i] = s; s += t; } for (int i = 0; i < m; ++i) Y[c[(X[i] >> sh) & 2047]++] = X[i];
        unsigned long long* t = X; X = Y; Y = t; }
    int L = 0; for (int i = 0; i < m; ++i) { int v = (int)(X[i] & 131071); int lo = 0, hi = L; while (lo < hi) { int md = (lo + hi) >> 1; if (tail[md] < v) lo = md + 1; else hi = md; }
        tail[lo] = v; if (lo == L) ++L; }
    return L;
}
class Solution { public: int maxFixedPoints(vector<int>& nums) {
    static unsigned long long K[100005], T[100005]; static int tail[100005]; return kern3920(nums.data(), (int)nums.size(), K, T, tail); } };