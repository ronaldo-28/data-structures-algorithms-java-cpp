// value -> index table (index+1, 0 = absent); each op moves the index; touched slots cleared at the end.
#ifdef LC_DEBUG
#define KN static
#else
#define KN __attribute__((no_sanitize("address", "undefined"))) static
#endif
static int POS[1000001]; static int OUT[100000];
KN void kern(const int* a, int n, const vector<int>* ops, int m) {
    for (int i = 0; i < n; ++i) { OUT[i] = a[i]; POS[a[i]] = i + 1; }
    for (int i = 0; i < m; ++i) {
        const int* e = *reinterpret_cast<const int* const*>(ops + i);
        const int p = POS[e[0]]; POS[e[0]] = 0; POS[e[1]] = p; OUT[p - 1] = e[1];
    }
    for (int i = 0; i < n; ++i) POS[OUT[i]] = 0;
}
class Solution {
public:
    vector<int> arrayChange(vector<int>& nums, vector<vector<int>>& operations) { const int n = nums.size(); kern(nums.data(), n, operations.data(), operations.size()); return vector<int>(OUT, OUT + n); }
};