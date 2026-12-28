class Solution {
public:
    long long extremumRatioSum(vector<int>& nums) {
        const int n = nums.size();
        vector<int> L(n, -1), R(n, n), ind;
        vector<vector<int>> lm(n);
        stack<int> s;
        for (int i = 0; i < n; ++i) {
            while (!s.empty() && nums[s.top()] >= nums[i]) {
                R[s.top()] = i;
                s.pop();
            }
            if (!s.empty()) L[i] = s.top();
            s.push(i);
            while (!ind.empty() && nums[ind.back()] <= nums[i]) {
                ind.pop_back();
            }
            ind.push_back(i);
            for (int x = nums[i];;) {
                x += nums[i];
                int left = 0, right = ind.size() - 1;
                while (left <= right) {
                    const int mid = (left + right) >> 1;
                    if (nums[ind[mid]] >= x) {
                        left = mid + 1;
                    } else {
                        right = mid - 1;
                    }
                }
                if (--left < 0 || ind[left] <= L[i]) break;
                lm[i].push_back(ind[left]);
            }
            
        }
       
        vector<vector<int>> rm(n);
        ind.clear();
        long long ans = n * (n + 1LL) / 2;
        for (int i = n - 1; i >= 0; --i) {
            long long total = (R[i] - i) * 1LL * (i - L[i]);
            while (!ind.empty() && nums[ind.back()] <= nums[i]) {
                ind.pop_back();
            }
            ind.push_back(i);
            for (int x = nums[i], j = 0;; ++j) {
                x += nums[i];
                int left = 0, right = ind.size() - 1;
                while (left <= right) {
                    const int mid = (left + right) >> 1;
                    if (nums[ind[mid]] >= x) {
                        left = mid + 1;
                    } else {
                        right = mid - 1;
                    }
                }
                long long rr = R[i] - i, ll = i - L[i];
                if (--left >= 0 && ind[left] < R[i]) {
                    rr = ind[left] - i;
                }
                if (j < lm[i].size()) {
                    ll = i - lm[i][j];
                }
                const long long temp = rr * ll;
                if (temp == total) break;
                ans += total - temp;
                
            }
            
        }
        return ans;
    }
};