class Solution {
public:
    std::vector<int> lexSmallestNegatedPerm(int n, long long target) {
        auto max = n * (n + 1LL) >> 1;
        if (max < std::abs(target) || target - max & 1) return {};
        std::vector<int> perm(n);
        //std::iota(perm.begin(), perm.end(), 1);
        auto delta = (max - target) >> 1;
        auto ptr = perm.begin();
        while (delta > n) {
            delta -= n;
            *ptr++ = -n;  
            n--;
        }
        if (delta) {
            *ptr++ = -delta;
        }
        for (int i = 1; i < delta; ++i) {
            *ptr++ = i;
        }
        for (int i = delta + 1; i <= n; ++i) {
            *ptr++ = i;
        }
        return perm;
    }
};