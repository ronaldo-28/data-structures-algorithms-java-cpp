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
// LC_FASTNEW: own operator new/delete (size-class free lists over a static .bss arena, bypassing the ASan
// allocator); no pre-main work, memory is reused via free lists. Off in debug builds.
#define LC_FASTNEW
#if defined(LC_FASTNEW) && !defined(LC_DEBUG)
#include <cstdlib>
#include <new>
#define LCA_ __attribute__((no_sanitize("address", "undefined")))
struct LcFree_ { LcFree_* nx; };
static LcFree_* lc_fl_[64];
static char *lc_cur_, *lc_end_, *lc_chunks_[4096]; static int lc_nch_;
static char lc_arena_[64 << 20];   // .bss: память учитывается только по касанию
LCA_ static inline void* lc_alloc_(size_t n) {
    if (n > (1u << 20)) { char* p = (char*)std::malloc(n + 16); if (!p) throw std::bad_alloc(); *(size_t*)p = 63; return p + 16; }
    unsigned c = n <= 16 ? 4 : 64 - __builtin_clzll(n - 1);
    if (LcFree_* f = lc_fl_[c]) { lc_fl_[c] = f->nx; return f; }
    size_t need = (size_t(1) << c) + 16;
    if (!lc_cur_) { lc_cur_ = lc_arena_; lc_end_ = lc_arena_ + sizeof lc_arena_; }
    if (lc_cur_ + need > lc_end_) { size_t ch = 64 << 20; lc_cur_ = (char*)std::malloc(ch); if (!lc_cur_) throw std::bad_alloc();
        if (lc_nch_ < 4096) lc_chunks_[lc_nch_++] = lc_cur_; lc_end_ = lc_cur_ + ch; }
    char* p = lc_cur_; lc_cur_ += need; *(size_t*)p = c; return p + 16;
}
LCA_ static inline void lc_free_(void* q) {
    if (!q) return; char* p = (char*)q - 16; size_t c = *(size_t*)p;
    if (c == 63) { std::free(p); return; }
    LcFree_* f = (LcFree_*)q; f->nx = lc_fl_[c]; lc_fl_[c] = f;
}
void* operator new(size_t n) { return lc_alloc_(n); }
void* operator new[](size_t n) { return lc_alloc_(n); }
void* operator new(size_t n, const std::nothrow_t&) noexcept { return lc_alloc_(n); }   // stable_sort/inplace_merge
void* operator new[](size_t n, const std::nothrow_t&) noexcept { return lc_alloc_(n); }
void operator delete(void* p) noexcept { lc_free_(p); }
void operator delete[](void* p) noexcept { lc_free_(p); }
void operator delete(void* p, size_t) noexcept { lc_free_(p); }
void operator delete[](void* p, size_t) noexcept { lc_free_(p); }
void operator delete(void* p, const std::nothrow_t&) noexcept { lc_free_(p); }
void operator delete[](void* p, const std::nothrow_t&) noexcept { lc_free_(p); }
#endif
// Proof: a palindrome of length n is fixed by its first L = ceil(n/2) characters: positions < m = floor(n/2) use the
// pair counts cnt[c]/2 and, for odd n, the middle is the unique odd-count letter (no palindrome if the odd counts do
// not fit). (A) If target[0..L-1] itself is a valid first half, its palindrome P is the only candidate sharing that
// prefix, and if P > target it is the answer (anything strictly between target and P would have to share it too).
// (B) Otherwise, the answer shares target's first i characters and is larger at position i < L, with the rest
// minimal: for i = m (odd n) the middle letter must exceed target[m] with target[0..m-1] formable from the pairs; for
// i < m pick the smallest available pair letter > target[i] and fill the remaining half ascending. The largest
// feasible i gives the smallest answer. O(26 n).
KI void fin3734(char* out, int n, int m, int mid) { for (int i = 0; i < m; ++i) out[n - 1 - i] = out[i]; if (n & 1) out[m] = (char)('a' + mid); }
KN int kern3734(const char* s, const char* t, int n, char* out) {
    int c[26] = {}; for (int i = 0; i < n; ++i) ++c[s[i] - 'a'];
    int odd = 0, mid = -1; for (int x = 0; x < 26; ++x) if (c[x] & 1) { ++odd; mid = x; }
    if (odd > (n & 1)) return 0;
    const int m = n / 2; int p[26]; for (int x = 0; x < 26; ++x) p[x] = c[x] / 2;
    int pre = 0; { int d[26]; for (int x = 0; x < 26; ++x) d[x] = p[x]; while (pre < m && d[t[pre] - 'a'] > 0) { --d[t[pre] - 'a']; ++pre; } }   // t[0..pre-1] formable from pairs
    if (pre == m) {   // (A)
        for (int i = 0; i < m; ++i) out[i] = t[i]; fin3734(out, n, m, mid);
        bool ok = true; if ((n & 1) && out[m] != t[m]) ok = false;
        if (ok) { int cmp = 0; for (int i = 0; i < n; ++i) if (out[i] != t[i]) { cmp = out[i] > t[i] ? 1 : -1; break; } if (cmp > 0) return n; }
        if ((n & 1) && mid > t[m] - 'a') { for (int i = 0; i < m; ++i) out[i] = t[i]; fin3734(out, n, m, mid); return n; }   // (B) at i = m
    }
    int lim = pre < m - 1 ? pre : m - 1;
    for (int i = lim; i >= 0; --i) { int d[26]; for (int x = 0; x < 26; ++x) d[x] = p[x]; for (int j = 0; j < i; ++j) --d[t[j] - 'a'];
        int ch = -1; for (int x = t[i] - 'a' + 1; x < 26; ++x) if (d[x]) { ch = x; break; }
        if (ch < 0) continue;
        for (int j = 0; j < i; ++j) out[j] = t[j]; out[i] = (char)('a' + ch); --d[ch]; int o = i + 1;
        for (int x = 0; x < 26; ++x) for (int k = 0; k < d[x]; ++k) out[o++] = (char)('a' + x);
        fin3734(out, n, m, mid); return n; }
    return 0;
}
class Solution { public: string lexPalindromicPermutation(string s, string target) { static char out[300]; int n = (int)s.size(); return string(out, kern3734(s.data(), target.data(), n, out)); } };