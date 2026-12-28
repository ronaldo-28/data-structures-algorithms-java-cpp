import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

class Solution {
    public int[] maxSubgraphScore(int n, int[][] edges, int[] good) {
        // Create an array to track the degree (number of connected edges) for each node.
        int[] degree = new int[n];
        
        // Create an array to store the XOR sum of neighbor indices for each node.
        // This trick lets us track dynamic parents without storing heavy adjacency lists during processing.
        // Q: how exactly? A: TBC. First, it's important to understand in simple language what xorParent[i]
        // means. It is the XOR sum of the unique number identifiers of the set of nodes that are
        // neighbours of node i.
        int[] xorParent = new int[n];
        
        // Artificially increase degree of root node 0 so it is not treated as a leaf early in the bottom-up phase.
        degree[0] = 2;
        
        // Populate degrees and XOR sums based on the provided tree edges.
        for (int[] edge : edges) {
            // Extract vertex a from edge.
            int u = edge[0];
            // Extract vertex b from edge.
            int v = edge[1];
            
            // Increment degree of vertex u.
            degree[u]++;
            // Increment degree of vertex v.
            degree[v]++;
            
            // Incorporate v into u's XOR sum.
            xorParent[u] ^= v;
            // Incorporate u into v's XOR sum.
            xorParent[v] ^= u;
        }
        
        // Initialize the dynamic programming table mapping 1 -> +1 (Good) and 0 -> -1 (Bad).
        int[] dp = new int[n];

        // Loop over each node to transform initial good/bad state into numeric base score.
        for (int i = 0; i < n; i++) {
            // Transform 1 to +1 and 0 to -1 using arithmetic bit shift.
            dp[i] = (good[i] << 1) - 1;
        }
        
        // Array acting as a stack/queue to store topological ordering from leaves up to root.
        int[] topoOrder = new int[n];

        // Index to track insertion position in topoOrder array.
        int topoIndex = 0;
        
        // Bottom-Up Phase: Leaf removal using topological processing loop.
        for (int startNode = 0; startNode < n; startNode++) {
            // Process current node while it behaves as a leaf (degree exactly 1).
            int curr = startNode;
            while (degree[curr] == 1) {
                // Record leaf node into our topological processing order.
                topoOrder[topoIndex++] = curr;
                // Zero out degree of processed node to mark it finished.
                degree[curr] = 0;
                
                // Identify parent node index using remaining XOR sum value.
                // me: there are two reasons why this works.
                // 1) at this point curr is a leaf.
                // 2) Either curr was a leaf in the original tree OR
                // it wasn't and so the contributions to xorParent[curr]
                // of its original children have been removed from xorParent
                // in previous iterations of this for-loop/while-loop structure
                // that we're currently in as we've been moving bottom-up
                // through this tree (assuming it's rooted at 0).
                int parent = xorParent[curr];
                
                // If subtree score at curr is positive, add it to parent's DP score.
                if (dp[curr] > 0) {
                    dp[parent] += dp[curr];
                }
                
                // Decrement parent's degree as leaf curr is removed.
                degree[parent]--;

                // Remove curr from parent's XOR sum to expose grandparent node index.
                xorParent[parent] ^= curr;
                
                // Advance iteration up to parent node.
                curr = parent;
            }
        }
        
        // Top-Down Phase: Re-rooting pass iterating backwards through topological order (Root -> Leaves).
        for (int i = topoIndex - 1; i >= 0; i--) {
            // Retrieve node index from reverse topological order.
            int curr = topoOrder[i];

            // Retrieve parent index from xorParent array.
            int parent = xorParent[curr];
            
            // Compute score contribution coming from parent side while excluding curr's own contribution.
            int parentContribution = dp[parent] - Math.max(0, dp[curr]);
            
            // If parent's exclusive contribution is positive, add it to curr's total score.
            dp[curr] += Math.max(0, parentContribution);
        }
        
        // Return computed maximum subgraph scores for all nodes.
        return dp;
    }
}