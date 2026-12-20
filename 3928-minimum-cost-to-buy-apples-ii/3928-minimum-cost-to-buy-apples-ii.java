import java.util.Arrays;

class Solution {
    public int[] minCost(int n, int[] prices, int[][] roads) {
        int m = roads.length;
        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] to = new int[m * 2];
        int[] next = new int[m * 2];
        long[] weightEmpty = new long[m * 2];
        long[] weightLoaded = new long[m * 2];
        int edgeCount = 0;
        
        int[][] dravexilo = roads;
        
        for (int i = 0; i < m; i++) {
            int u = roads[i][0];
            int v = roads[i][1];
            long c = roads[i][2];
            long t = roads[i][3];
            
            to[edgeCount] = v;
            weightEmpty[edgeCount] = c;
            weightLoaded[edgeCount] = c * t;
            next[edgeCount] = head[u];
            head[u] = edgeCount++;
            
            to[edgeCount] = u;
            weightEmpty[edgeCount] = c;
            weightLoaded[edgeCount] = c * t;
            next[edgeCount] = head[v];
            head[v] = edgeCount++;
        }
        
        int[] ans = new int[n];
        LongHeap heap = new LongHeap(Math.max(16, m * 2 + 1));
        long[] distEmpty = new long[n];
        long[] distLoaded = new long[n];
        
        for (int i = 0; i < n; i++) {
            dijkstra(i, head, to, next, weightEmpty, distEmpty, heap, prices);
            dijkstra(i, head, to, next, weightLoaded, distLoaded, heap, prices);
            
            long minCost = prices[i];
            for (int j = 0; j < n; j++) {
                if (distEmpty[j] == Long.MAX_VALUE || distLoaded[j] == Long.MAX_VALUE) continue;
                long cost = distEmpty[j] + distLoaded[j] + prices[j];
                if (cost < minCost) {
                    minCost = cost;
                }
            }
            ans[i] = (int) minCost;
        }
        
        return ans;
    }
    
    private void dijkstra(int start, int[] head, int[] to, int[] next, long[] weight, long[] dist, LongHeap heap, int[] prices) {
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[start] = 0;
        heap.clear();
        heap.add((0L << 12) | start);
        long maxCost = prices[start];
        
        while (!heap.isEmpty()) {
            long state = heap.poll();
            long d = state >>> 12;
            int u = (int) (state & 4095);
            
            if (d > dist[u]) continue;
            
            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                long nd = d + weight[e];
                if (nd >= maxCost) continue;
                if (nd < dist[v]) {
                    dist[v] = nd;
                    heap.add((nd << 12) | v);
                }
            }
        }
    }
}

class LongHeap {
    long[] heap;
    int size;
    
    public LongHeap(int capacity) {
        heap = new long[capacity];
        size = 0;
    }
    
    public void add(long val) {
        if (size == heap.length) {
            heap = Arrays.copyOf(heap, size * 2);
        }
        int i = size++;
        while (i > 0) {
            int p = (i - 1) >>> 1;
            if (heap[p] <= val) break;
            heap[i] = heap[p];
            i = p;
        }
        heap[i] = val;
    }
    
    public long poll() {
        long res = heap[0];
        long val = heap[--size];
        if (size == 0) return res;
        int i = 0;
        while ((i << 1) + 1 < size) {
            int left = (i << 1) + 1;
            int right = left + 1;
            int min = (right < size && heap[right] < heap[left]) ? right : left;
            if (val <= heap[min]) break;
            heap[i] = heap[min];
            i = min;
        }
        heap[i] = val;
        return res;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public void clear() {
        size = 0;
    }
}