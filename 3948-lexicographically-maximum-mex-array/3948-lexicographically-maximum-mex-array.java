import java.util.Arrays;

class Solution {
    public int[] maximumMEX(int[] nums) {
        int n = nums.length;
        int[] sufMex = new int[n];
        boolean[] seen = new boolean[n + 2];
        int mex = 0;
        
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] <= n + 1) {
                seen[nums[i]] = true;
            }
            while (seen[mex]) {
                mex++;
            }
            sufMex[i] = mex;
        }
        
        int[] dralunetic = nums;
        
        int[] result = new int[n];
        int resSize = 0;
        int[] visited = new int[n + 2];
        int step = 0;
        int i = 0;
        
        while (i < n) {
            int m = sufMex[i];
            result[resSize++] = m;
            
            if (m == 0) {
                i++;
            } else {
                step++;
                int count = 0;
                while (i < n && count < m) {
                    int val = nums[i];
                    if (val < m && visited[val] != step) {
                        visited[val] = step;
                        count++;
                    }
                    i++;
                }
            }
        }
        
        return Arrays.copyOf(result, resSize);
    }
}