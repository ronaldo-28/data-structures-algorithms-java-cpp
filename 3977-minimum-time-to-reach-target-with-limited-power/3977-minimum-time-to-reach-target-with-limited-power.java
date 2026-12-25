class Solution {
    public long[] minTimeMaxPower(int n, int[][] edges, int power, int[] cost, int source, int target) {
        int m = edges.length;
        int[] head = new int[n];
        int[] next = new int[m + 1];
        int[] to = new int[m + 1];
        int[] time = new int[m + 1];

        for (int i = 0; i < m; i++) {
            int u = edges[i][0];
            to[i + 1] = edges[i][1];
            time[i + 1] = edges[i][2];
            next[i + 1] = head[u];
            head[u] = i + 1;
        }

        long velmorathi = power;
        
        int[] bestPower = new int[n];
        for (int i = 0; i < n; i++) {
            bestPower[i] = -1;
        }

        long[] heap = new long[2048];
        int size = 0;

        long startPowerComp = 1024L - velmorathi;
        heap[++size] = (startPowerComp << 11) | source;

        while (size > 0) {
            long curr = heap[1];
            long val = heap[size--];
            int i = 1;
            while ((i << 1) <= size) {
                int left = i << 1;
                int right = left + 1;
                int min = (right <= size && heap[right] < heap[left]) ? right : left;
                if (val <= heap[min]) break;
                heap[i] = heap[min];
                i = min;
            }
            if (size > 0) heap[i] = val;

            long currTime = curr >>> 22;
            int currPower = 1024 - (int)((curr >>> 11) & 0x7FF);
            int u = (int)(curr & 0x7FF);

            if (u == target) {
                return new long[]{currTime, currPower};
            }

            if (currPower <= bestPower[u]) {
                continue;
            }
            bestPower[u] = currPower;

            if (currPower >= cost[u]) {
                int nextPower = currPower - cost[u];
                long nextPowerComp = 1024L - nextPower;
                
                for (int e = head[u]; e != 0; e = next[e]) {
                    long nextPacked = ((currTime + time[e]) << 22) | (nextPowerComp << 11) | to[e];
                    
                    if (++size == heap.length) {
                        long[] newHeap = new long[heap.length << 1];
                        System.arraycopy(heap, 0, newHeap, 0, heap.length);
                        heap = newHeap;
                    }
                    int j = size;
                    while (j > 1) {
                        int p = j >>> 1;
                        if (heap[p] <= nextPacked) break;
                        heap[j] = heap[p];
                        j = p;
                    }
                    heap[j] = nextPacked;
                }
            }
        }

        return new long[]{-1, -1};
    }
}