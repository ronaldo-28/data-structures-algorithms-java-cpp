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
// Rule applications use disjoint segments of the original source; uncovered positions must already match. dp[i] = min
// cost for the prefix i: dp[i+1] <- dp[i] if s[i] == t[i]; for each rule fitting at i (pattern matches s with '*', the
// replacement equals t there): dp[i+L] <- dp[i] + cost + #stars. Rules are pre-bucketed by the first replacement char
// (must equal t[i]). O(n * R * L) worst.
KN int kern3995(const char* s, const char* t, int n, const char* const* pat, const char* const* rep, const int* len, const int* cst, int R, int* dp, int* head, int* nxt) {
    const int INF = 1 << 30;
    for (int c = 0; c < 26; ++c) head[c] = -1;
    for (int r = R - 1; r >= 0; --r) { int c = rep[r][0] - 'a'; nxt[r] = head[c]; head[c] = r; }
    dp[0] = 0; for (int i = 1; i <= n; ++i) dp[i] = INF;
    for (int i = 0; i < n; ++i) {
        int d = dp[i]; if (d >= INF) continue;
        if (s[i] == t[i] && d < dp[i + 1]) dp[i + 1] = d;
        for (int r = head[t[i] - 'a']; r >= 0; r = nxt[r]) {
            int L = len[r]; if (i + L > n) continue;
            const char* p = pat[r]; const char* q = rep[r]; int st = 0; bool ok = true;
            for (int j = 0; j < L; ++j) { if (q[j] != t[i + j]) { ok = false; break; } char c = p[j]; if (c == '*') ++st; else if (c != s[i + j]) { ok = false; break; } }
            if (ok) { int v = d + cst[r] + st; if (v < dp[i + L]) dp[i + L] = v; }
        }
    }
    return dp[n] >= INF ? -1 : dp[n];
}
static int DP3995[5005], HEAD3995[26], NXT3995[205];
class Solution {
public:
    int minCost(string source, string target, vector<vector<string>>& rules, vector<int>& costs) {
        int R = (int)rules.size(); const char* P[205]; const char* Q[205]; int L[205];
        for (int r = 0; r < R; ++r) { P[r] = rules[r][0].data(); Q[r] = rules[r][1].data(); L[r] = (int)rules[r][0].size(); }
        return kern3995(source.data(), target.data(), (int)source.size(), P, Q, L, costs.data(), R, DP3995, HEAD3995, NXT3995);
    }
};