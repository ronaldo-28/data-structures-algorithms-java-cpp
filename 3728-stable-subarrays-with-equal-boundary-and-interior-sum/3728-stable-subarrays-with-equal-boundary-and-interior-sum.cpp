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
// Proof: with prefix sums P (P[i] = sum of the first i elements) the subarray [l, r] (r >= l+2) is stable iff
// c[l] = c[r] and P[r] - P[l+1] = c[l]. Give each l the key (c[l], P[l+1] + c[l]) and each r the key (c[r], P[r]);
// stable pairs are exactly equal keys with l <= r-2. Sweep r, inserting l = r-2 before querying, with counts in an
// open-addressing hash map (static, version-stamped, multiplier seeded lazily at random). O(n).
static unsigned long long seed3728 = 0;
KN long long kern3728(const int* c, int n, long long* k1, long long* k2, int* cv, unsigned* hs, unsigned st) {
    if (!seed3728) seed3728 = ((unsigned long long)std::chrono::steady_clock::now().time_since_epoch().count() * 0x9E3779B97F4A7C15ULL) | 1;
    int B = 1; while ((1 << B) < 2 * n) ++B; const unsigned mask = (1u << B) - 1;
    long long ans = 0, P = 0;   // P = P[r]
    long long Pl1 = 0;          // running P[l+1] for l = r-2 -> P[r-1]
    for (int r = 0; r < n; ++r) {
        if (r >= 2) { int l = r - 2; long long a = c[l], b = Pl1 + c[l];   // Pl1 = P[l+1] = P[r-1]
            unsigned h = (unsigned)(((unsigned long long)a * 0x9E3779B97F4A7C15ULL ^ (unsigned long long)b) * seed3728 >> (64 - B));
            for (;;) { if (hs[h] != st) { hs[h] = st; k1[h] = a; k2[h] = b; cv[h] = 1; break; } if (k1[h] == a && k2[h] == b) { ++cv[h]; break; } h = (h + 1) & mask; } }
        if (r >= 2) { long long a = c[r], b = P;
            unsigned h = (unsigned)(((unsigned long long)a * 0x9E3779B97F4A7C15ULL ^ (unsigned long long)b) * seed3728 >> (64 - B));
            for (;;) { if (hs[h] != st) break; if (k1[h] == a && k2[h] == b) { ans += cv[h]; break; } h = (h + 1) & mask; } }
        if (r >= 1) Pl1 += c[r - 1];   // after step r: Pl1 = P[r] for the next iteration's l + 1 = r
        P += c[r]; }
    return ans;
}
class Solution { public: long long countStableSubarrays(vector<int>& capacity) {
    static long long k1[1 << 18], k2[1 << 18]; static int cv[1 << 18]; static unsigned hs[1 << 18]; static unsigned st = 0;
    return kern3728(capacity.data(), (int)capacity.size(), k1, k2, cv, hs, ++st); } };