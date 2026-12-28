class Solution {
public:
    long long maxProduct(const vector<int>& nums) {
        int max1 = 0, max2 = 0;

        for (int num : nums) {
            num = abs(num);

            if (max1 <= num) {
                max2 = max1;
                max1 = num;
            }
            else if (max2 <= num) {
                max2 = num;
            }
        }

        return max1 * 100'000LL * max2;
    }
};