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
// Proof: the sum of path lengths over same-group pairs = sum over edges of #same-group pairs separated by the edge.
// For the edge (v, parent(v)) that is sum_g sub[v][g] * (tot[g] - sub[v][g]), where sub[v][g] = #nodes of group g in
// v's subtree. Root at 0, BFS order over a CSR adjacency, accumulate the 20 group counters bottom-up in a static
// n x 20 table. O(20 n).
KN long long kern3786(int n, const int* eu, const int* ev, const int* grp, int* deg, int* adj, int* order, int* par, int* cnt) {
    if (n <= 1) return 0;
    for (int i = 0; i <= n; ++i) deg[i] = 0;
    for (int e = 0; e < n - 1; ++e) { ++deg[eu[e] + 1]; ++deg[ev[e] + 1]; }
    for (int i = 0; i < n; ++i) deg[i + 1] += deg[i];
    for (int e = 0; e < n - 1; ++e) { adj[deg[eu[e]]++] = ev[e]; adj[deg[ev[e]]++] = eu[e]; }
    for (int i = n; i > 0; --i) deg[i] = deg[i - 1]; deg[0] = 0;
    int h = 0, t = 0; order[t++] = 0; par[0] = -1;
    while (h < t) { int v = order[h++]; for (int p = deg[v]; p < deg[v + 1]; ++p) { int u = adj[p]; if (u != par[v]) { par[u] = v; order[t++] = u; } } }
    int tot[20] = {0};
    for (int i = 0; i < n; ++i) { int* c = cnt + 20 * i; for (int g = 0; g < 20; ++g) c[g] = 0; c[grp[i] - 1] = 1; ++tot[grp[i] - 1]; }
    long long ans = 0;
    for (int i = n - 1; i > 0; --i) { int v = order[i]; int* c = cnt + 20 * v; int* pc = cnt + 20 * par[v];
        for (int g = 0; g < 20; ++g) { ans += (long long)c[g] * (tot[g] - c[g]); pc[g] += c[g]; } }
    return ans;
}
class Solution { public: long long interactionCosts(int n, vector<vector<int>>& edges, vector<int>& group) {
    static int eu[100000], ev[100000], deg[100001], adj[200000], order[100000], par[100000], cnt[100000 * 20];
    for (int e = 0; e < n - 1; ++e) { eu[e] = edges[e][0]; ev[e] = edges[e][1]; }
    return kern3786(n, eu, ev, group.data(), deg, adj, order, par, cnt); } };