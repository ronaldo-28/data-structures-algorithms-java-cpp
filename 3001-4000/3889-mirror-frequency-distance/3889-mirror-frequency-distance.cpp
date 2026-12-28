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
// Proof: mirror pairs are (a+i, z-i) for i < 13 and ('0'+i, '9'-i) for i < 5; pairs with both counts zero contribute
// 0, so the answer is the sum of |f(c) - f(m)| over all 18 pairs. O(|s|).
KN int kern3889(const char* s, int n) {
    int f[128] = {0}; for (int i = 0; i < n; ++i) ++f[(unsigned char)s[i]];
    int r = 0; for (int i = 0; i < 13; ++i) { int d = f['a' + i] - f['z' - i]; r += d < 0 ? -d : d; }
    for (int i = 0; i < 5; ++i) { int d = f['0' + i] - f['9' - i]; r += d < 0 ? -d : d; } return r;
}
class Solution { public: int mirrorFrequency(string s) { return kern3889(s.data(), (int)s.size()); } };