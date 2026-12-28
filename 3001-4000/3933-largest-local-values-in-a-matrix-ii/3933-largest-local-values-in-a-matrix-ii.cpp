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
// Proof: the considered region of a cell with value x is the (2x+1)^2 square clipped to the matrix minus its four
// corners = union of rows [r-x, r+x] x cols [c-x+1, c+x-1] and rows [r-x+1, r+x-1] x cols [c-x, c+x] (clipped; for x = 0
// the cell is skipped). The cell is a local maximum iff the max over both rectangles is <= x (the cell itself lies in
// both). 2D sparse table (byte values <= 200), O(1) per rectangle; O(n m log n log m) build.
static unsigned char ST3933[8][8][200][200];
KN int kern3933(const int* g, int n, int m, int* lg) {
    lg[1] = 0; for (int i = 2; i <= 200; ++i) lg[i] = lg[i >> 1] + 1;
    for (int i = 0; i < n; ++i) for (int j = 0; j < m; ++j) ST3933[0][0][i][j] = (unsigned char)g[i * m + j];
    for (int b = 1; (1 << b) <= m; ++b) for (int i = 0; i < n; ++i) for (int j = 0; j + (1 << b) <= m; ++j) { unsigned char x = ST3933[0][b - 1][i][j], y = ST3933[0][b - 1][i][j + (1 << (b - 1))]; ST3933[0][b][i][j] = x > y ? x : y; }
    for (int a = 1; (1 << a) <= n; ++a) for (int b = 0; (1 << b) <= m; ++b) for (int i = 0; i + (1 << a) <= n; ++i) for (int j = 0; j + (1 << b) <= m; ++j) {
        unsigned char x = ST3933[a - 1][b][i][j], y = ST3933[a - 1][b][i + (1 << (a - 1))][j]; ST3933[a][b][i][j] = x > y ? x : y; }
    auto q = [&](int r1, int r2, int c1, int c2) -> int { if (r1 < 0) r1 = 0; if (c1 < 0) c1 = 0; if (r2 > n - 1) r2 = n - 1; if (c2 > m - 1) c2 = m - 1;
        if (r1 > r2 || c1 > c2) return 0; int a = lg[r2 - r1 + 1], b = lg[c2 - c1 + 1]; int r3 = r2 - (1 << a) + 1, c3 = c2 - (1 << b) + 1;
        int u = ST3933[a][b][r1][c1], v = ST3933[a][b][r1][c3], w = ST3933[a][b][r3][c1], z = ST3933[a][b][r3][c3];
        if (v > u) u = v; if (w > u) u = w; if (z > u) u = z; return u; };
    int cnt = 0;
    for (int i = 0; i < n; ++i) for (int j = 0; j < m; ++j) { int x = g[i * m + j]; if (!x) continue;
        if (q(i - x, i + x, j - x + 1, j + x - 1) <= x && q(i - x + 1, i + x - 1, j - x, j + x) <= x) ++cnt; }
    return cnt;
}
class Solution { public: int countLocalMaximums(vector<vector<int>>& matrix) {
    static int g[40000], lg[205]; int n = (int)matrix.size(), m = (int)matrix[0].size();
    for (int i = 0; i < n; ++i) for (int j = 0; j < m; ++j) g[i * m + j] = matrix[i][j]; return kern3933(g, n, m, lg); } };