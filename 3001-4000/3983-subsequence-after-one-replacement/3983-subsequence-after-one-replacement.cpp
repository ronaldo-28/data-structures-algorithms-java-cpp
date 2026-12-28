#pragma GCC optimize("O3,unroll-loops")
#pragma GCC target("avx2,bmi,bmi2,popcnt")

#include <cstring>
#include <iostream>
#include <string>

using namespace std;

namespace {
    const auto fast_io = []() {
        ios_base::sync_with_stdio(false);
        cin.tie(nullptr);
        return 0;
    }();

    inline const char* find_char(const char* p, const char* end, char c) {
        if (*p == c) return p;
        const char* lim = (end - p < 8) ? end : (p + 8);
        while (++p < lim) {
            if (*p == c) return p;
        }
        if (p == end) return nullptr;
        return static_cast<const char*>(memchr(p, static_cast<unsigned char>(c), static_cast<size_t>(end - p)));
    }
}

class Solution {
public:
    bool canMakeSubsequence(const string& s, const string& t) {
        const int n = static_cast<int>(s.size());
        const int m = static_cast<int>(t.size());
        if (n > m) return false;
        if (n <= 1) return true;

        const char* __restrict ps = s.data();
        const char* const pt = t.data();
        const char* const tend = pt + m;

        const char* pa = pt;
        const char* pb = pt;

        for (int i = 0; i < n - 1; ++i) {
            const char c = ps[i];
            const char* q = (pb < pa) ? find_char(pb, pa, c) : nullptr;
            pb = q ? (q + 1) : (pa + 1);

            const char* lim = tend - (n - 1 - i);
            const char* r = find_char(pa, lim, c);
            if (!r) {
                for (int k = i + 1; k < n; ++k) {
                    const char* k_lim = tend - (n - 1 - k);
                    if (pb >= k_lim) return false;
                    const char* p = find_char(pb, k_lim, ps[k]);
                    if (!p) return false;
                    pb = p + 1;
                }
                return true;
            }
            pa = r + 1;
        }

        return true;
    }
};