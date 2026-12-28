class Solution {
public:
    long long countBalanced(long long low, long long high) {
        auto g = [](long long n) {
            string s = to_string(n);
            long long f[2][150] = {}, h[2][150];
            f[1][75] = 1;
            for (int i = 0; i < s.size(); i++) {
                memset(h, 0, sizeof h);
                for (int t = 0; t < 2; t++)
                    for (int j = 0; j < 150; j++)
                        if (f[t][j])
                            for (int c = 0; c <= (t ? s[i] - '0' : 9); c++)
                                h[t && c == s[i] - '0'][j + (i % 2 ? -c : c)] += f[t][j];
                memcpy(f, h, sizeof f);
            }
            return f[0][75] + f[1][75];
        };
        return g(high) - g(low - 1);
    }
};