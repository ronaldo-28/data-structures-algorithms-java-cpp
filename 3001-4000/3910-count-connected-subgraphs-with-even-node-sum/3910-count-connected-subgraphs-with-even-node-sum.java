class Solution {
    public int evenSumSubgraphs(int[] nums, int[][] edges) {
        int n = nums.length, ones = 0;
        int[] neighbors = new int[n];
        for (int i = 0; i < n; i++) if (nums[i] == 1) ones |= 1 << i;
        for (int[] edge : edges) {
            neighbors[edge[0]] |= 1 << edge[1];
            neighbors[edge[1]] |= 1 << edge[0];
        }
        int answer = 0;
        for (int mask = 1; mask < (1 << n); mask++) {
            if ((Integer.bitCount(mask & ones) & 1) != 0) continue;
            int queue = mask & -mask, visited = queue;
            while (queue != 0 && visited != mask) {
                int u = Integer.numberOfTrailingZeros(queue);
                queue &= queue - 1;
                int extra = neighbors[u] & mask & ~visited;
                queue |= extra;
                visited |= extra;
            }
            if (visited == mask) answer++;
        }
        return answer;
    }
}