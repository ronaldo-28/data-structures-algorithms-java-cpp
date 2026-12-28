// Defines the main Solution container class for the algorithmic problem
class Solution {

    // Defines a static nested Node class representing elements in our circular doubly linked list
    static class Node {

        // Stores the current cost required to make this element a peak
        int cost;

        // Stores the index of the left neighbor in the doubly linked list
        int L;

        // Stores the index of the right neighbor in the doubly linked list
        int R;

        // Flag indicating whether this node has been removed or merged
        boolean dead;

        // Constructor to initialize a node with its cost, left, and right pointers
        Node(int cost, int L, int R) {
            // Assigns the passed cost parameter to the node's cost field
            this.cost = cost;

            // Assigns the passed left index parameter to the node's L pointer
            this.L = L;

            // Assigns the passed right index parameter to the node's R pointer
            this.R = R;

            // Initializes the dead status flag to false since the node is active
            this.dead = false;
        }
    }

    // Method to calculate the minimum operations needed to achieve at least k peaks in a circular array
    public int minOperations(int[] nums, int k) {

        // Stores the total number of elements in the circular array
        int n = nums.length;

        // Checks if the requested number of peaks exceeds the theoretical maximum possible for n elements
        if (k > n / 2) {
            // Returns -1 because placing k non-adjacent peaks is mathematically impossible
            return -1;
        }

        // Checks if zero peaks are requested as a base case
        if (k == 0) {
            // Returns 0 operations since no peaks need to be created
            return 0;
        }

        // Allocates an array of Node objects to maintain our circular doubly linked list
        Node[] nodes = new Node[n];

        // Initializes a min-heap priority queue to store and retrieve the minimum cost elements efficiently
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        // Iterates through each index of the array to compute initial costs and establish neighbor relationships
        for (int i = 0; i < n; i++) {
            // Determines the left neighbor index, wrapping around to n - 1 if i is 0
            int leftIdx = (i == 0) ? n - 1 : i - 1;

            // Determines the right neighbor index, wrapping around to 0 if i is n - 1
            int rightIdx = (i == n - 1) ? 0 : i + 1;

            // Computes the minimum value required for nums[i] to strictly exceed both its neighbors
            int target = Math.max(nums[leftIdx], nums[rightIdx]) + 1;

            // Computes the operation cost by subtracting nums[i] from target, floored at zero
            int cost = Math.max(0, target - nums[i]);

            // Instantiates a new Node for the current index with its cost and neighbor pointers
            nodes[i] = new Node(cost, leftIdx, rightIdx);

            // Pushes the cost and index pair into the priority queue for greedy extraction
            pq.offer(new int[]{cost, i});
        }

        // Initializes a running counter to accumulate the total minimum operations required
        int ans = 0;

        // Loops to greedily extract the best k peaks until k reaches zero or the queue is empty
        while (k > 0 && !pq.isEmpty()) {
            // Polls the smallest cost element pair from the top of the priority queue
            // me: greedy move
            int[] top = pq.poll();

            // Extracts the cost value from the polled array
            int cost = top[0];

            // Extracts the node index u from the polled array
            int u = top[1];

            // Checks if this node has been marked as dead due to a prior merge or removal
            if (nodes[u].dead) {
                // Skips this stale priority queue entry and continues the loop
                continue;
            }

            // Adds the current minimum cost to the total accumulated operations sum
            ans += cost;

            // Decrements the remaining peaks counter k by one
            k--;

            // Retrieves the left neighbor index of the currently chosen node u
            int l = nodes[u].L;

            // Retrieves the right neighbor index of the currently chosen node u
            int r = nodes[u].R;

            // Marks the left neighbor node as dead because adjacent peaks are prohibited
            nodes[l].dead = true;

            // Marks the right neighbor node as dead because adjacent peaks are prohibited
            nodes[r].dead = true;

            // Applies the greedy-with-undo formula to create a super-node representing regret
            nodes[u].cost = nodes[l].cost + nodes[r].cost - nodes[u].cost;

            // Pushes the updated super-node cost and its index back into the priority queue
            pq.offer(new int[]{nodes[u].cost, u});

            // Updates the left pointer of node u to skip over the dead left neighbor
            nodes[u].L = nodes[l].L;

            // Updates the right pointer of node u to skip over the dead right neighbor
            nodes[u].R = nodes[r].R;

            // Reconnects the predecessor of the left neighbor to point forward to u
            nodes[nodes[u].L].R = u;

            // Reconnects the successor of the right neighbor to point backward to u
            nodes[nodes[u].R].L = u;
        }

        // Returns the total accumulated minimum operations required to achieve k peaks
        // me: at this point, this value will never be -1. It will always be greater than 0. 
        // This is because if k is at most n/2, it's always possible to
        // make the array contain at least k peaks. 
        return ans;
    }
}