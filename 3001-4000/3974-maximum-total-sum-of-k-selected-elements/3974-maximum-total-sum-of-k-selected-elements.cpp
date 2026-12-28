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
// Step t (0-based) can earn x * max(1, mul - t); factors and values are positive, so pairing the k largest values with
// the factors in decreasing order is optimal (rearrangement). Counting sort over values <= 1e5 (partial_sort when n is
// small relative to the max value). O(n + V) / O(n log k).
KN long long kern3974(const int* a, int n, int k, int mul, int* cnt) {
    int mx = 0; for (int i = 0; i < n; ++i) if (a[i] > mx) mx = a[i];
    if ((long long)n * 16 < mx) {   // few elements: sort instead of a value-range counting pass
        static int b[100005]; for (int i = 0; i < n; ++i) b[i] = a[i];
        partial_sort(b, b + k, b + n, [](int x, int y) { return x > y; });
        long long s = 0; for (int t = 0; t < k; ++t) { long long f = mul - t; s += (long long)b[t] * (f > 1 ? f : 1); }
        return s;
    }
    for (int v = 0; v <= mx; ++v) cnt[v] = 0;
    for (int i = 0; i < n; ++i) ++cnt[a[i]];
    long long s = 0; int t = 0;
    for (int v = mx; v >= 1 && t < k; --v) for (int c = cnt[v]; c > 0 && t < k; --c, ++t) { long long f = mul - t; s += (long long)v * (f > 1 ? f : 1); }
    return s;
}
static int CNT3974[100005];
class Solution { public: long long maxSum(vector<int>& nums, int k, int mul) { return kern3974(nums.data(), (int)nums.size(), k, mul, CNT3974); } };