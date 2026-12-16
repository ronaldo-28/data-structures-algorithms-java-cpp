class Solution {
public:
    int longestSubarray(vector<int>& nums) {
        int N = size(nums);
        if (N <= 2) return N;

        int best = 2, p = -(nums[0] <= nums[1]);
        for (int i = 2, j = p+1; i < N; ++i) if (nums[i-1] > nums[i]) {
            best = max(best, i - p);
            p = nums[i-2] <= nums[i] || i+1 < N && nums[i-1] <= nums[i+1] ? j : i-1;
            j = i;
        }
        return p < 0 ? N : max(best, N-p);
    }
};