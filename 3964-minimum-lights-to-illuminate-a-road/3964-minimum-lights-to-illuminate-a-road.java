class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        // Difference array to efficiently mark illuminated intervals in O(1) per bulb
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int activeBulbs = 0;
        int additionalBulbs = 0;
        int i = 0;

        while (i < n) {
            activeBulbs += diff[i];

            if (activeBulbs == 0) {
                // Position i is dark. Place a new bulb at i + 1 so it covers [i, i + 1, i + 2].
                // We can jump straight to i + 3 while updating activeBulbs for the skipped indices.
                additionalBulbs++;

                // Maintain the running prefix sum of diff for i + 1 and i + 2
                if (i + 1 < n) {
                    activeBulbs += diff[i + 1];
                }
                if (i + 2 < n) {
                    activeBulbs += diff[i + 2];
                }
                i += 3;
            } else {
                i++;
            }
        }

        return additionalBulbs;
    }
}