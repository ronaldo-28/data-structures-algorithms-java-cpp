import java.util.Arrays;

class Solution {
    public long finishTime(int n, int[][] edges, int[] baseTime) {
        int[] parent = new int[n], remaining = new int[n], queue = new int[n];
        for (int[] e : edges) {
            parent[e[1]] = e[0];
            remaining[e[0]]++;
        }
        long[] min = new long[n], max = new long[n];
        Arrays.fill(min, Long.MAX_VALUE);
        int size = 0;
        for (int i = 0; i < n; i++) if (remaining[i] == 0) queue[size++] = i;
        for (int i = 0; i < size; i++) {
            int u = queue[i];
            long finish = baseTime[u];
            if (min[u] != Long.MAX_VALUE) finish += max[u] + (max[u] - min[u]);
            if (u == 0) return finish;
            int p = parent[u];
            min[p] = Math.min(min[p], finish);
            max[p] = Math.max(max[p], finish);
            if (--remaining[p] == 0) queue[size++] = p;
        }
        return 0;
    }
}