
class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;

        long sumMax = 0;
        long sumMin = 0;

        // Calculate contribution of maximum elements
        for (int i = 0; i < n; i++) {

            int left = i - 1;
            while (left >= 0 && nums[left] <= nums[i]) {
                left--;
            }

            int right = i + 1;
            while (right < n && nums[right] < nums[i]) {
                right++;
            }

            long count = (long)(i - left) * (right - i);

            sumMax += count * nums[i];
        }

        // Calculate contribution of minimum elements
        for (int i = 0; i < n; i++) {

            int left = i - 1;
            while (left >= 0 && nums[left] >= nums[i]) {
                left--;
            }

            int right = i + 1;
            while (right < n && nums[right] > nums[i]) {
                right++;
            }

            long count = (long)(i - left) * (right - i);

            sumMin += count * nums[i];
        }

        return sumMax - sumMin;
    }
}