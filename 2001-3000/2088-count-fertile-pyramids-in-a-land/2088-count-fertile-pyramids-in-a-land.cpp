#include <cstring>
#include <iostream>
#include <vector>

using namespace std;

#ifndef LC_DEBUG
#define KN static __attribute__((noinline, no_sanitize("address", "undefined")))
static const int lc_io_ = [] {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    return 0;
}();
#else
#define KN static
#endif

static short R0[100008], R1[100008];

// Two-pass DP over fertile grid (1 = fertile, 0 = barren); skips when m < 2 or n < 3.
// step = -1 counts downward (inverse) pyramids; step = +1 counts upward (regular) pyramids.
KN int pass(const vector<int>* rows, int m, int n, int start, int step) {
    short* prv = R0;
    short* cur = R1;
    memset(R0, 0, sizeof(short) * (n + 2));
    memset(R1, 0, sizeof(short) * (n + 2));
    int total = 0;

    for (int t = 0, i = start; t < m; ++t, i += step) {
        const int* __restrict g = rows[i].data();
        const short* __restrict p = prv;
        short* __restrict c = cur + 1; // padded left/right with 0s
        int row_sum = 0;

        for (int j = 0; j < n; ++j) {
            int mn = p[j] < p[j + 1] ? p[j] : p[j + 1];
            if (p[j + 2] < mn) mn = p[j + 2];
            // If g[j] == 1, f = mn + 1 and adds mn pyramids; if g[j] == 0, f = 0 and adds 0.
            const int gg = g[j];
            const int f = (mn + 1) & -gg;
            c[j] = (short)f;
            row_sum += f - gg;
        }

        total += row_sum;
        short* tmp = prv;
        prv = cur;
        cur = tmp;
    }
    return total;
}

class Solution {
public:
    int countPyramids(vector<vector<int>>& grid) {
        const int m = (int)grid.size(), n = (int)grid[0].size();
        if (m < 2 || n < 3) return 0;
        return pass(grid.data(), m, n, m - 1, -1) + pass(grid.data(), m, n, 0, 1);
    }
};