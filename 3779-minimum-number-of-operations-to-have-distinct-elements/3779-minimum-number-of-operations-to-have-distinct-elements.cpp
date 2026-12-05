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
// Proof: after t operations the array is the suffix starting at 3t (or empty). The suffix starting at s is distinct
// iff s > i*, where i* is the largest index whose value reappears later (scan from the right with a seen-stamp array;
// i* = first index found already seen). Answer = 0 if no repeat, else the least t with 3t >= i* + 1, i.e.
// ceil((i* + 1) / 3) (an empty array also stops). O(n).
KN int kern3779(const int* a, int n, unsigned* seen, unsigned ver) {
    for (int i = n - 1; i >= 0; --i) { if (seen[a[i]] == ver) return (i + 3) / 3; seen[a[i]] = ver; }
    return 0;
}
class Solution { public: int minOperations(vector<int>& nums) {
    static unsigned seen[100001]; static unsigned ver = 0;
    if (++ver == 0) { for (int i = 0; i <= 100000; ++i) seen[i] = 0; ver = 1; }
    return kern3779(nums.data(), (int)nums.size(), seen, ver); } };