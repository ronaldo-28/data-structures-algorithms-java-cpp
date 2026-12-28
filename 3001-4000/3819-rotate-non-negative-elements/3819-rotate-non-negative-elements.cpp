class Solution {
public:
    vector<int> rotateElements(vector<int>& nums, int k) {
        const int n{static_cast<int>(nums.size())};
        static pair<int, int> arr[100'000]{};
        int sp{0};
        for (int i{0}; i < n; ++i) {
            const int x{nums[i]};
            if (x >= 0) arr[sp++] = {i, x};
        }
        for (int i{0}; i < sp; ++i) nums[arr[i].first] = arr[(i + k) % sp].second;
        return move(nums);
    }
};