class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length, n = grid[0].length;
        int[][] vis = new int[m][n];
        Queue<int[]> q = new ArrayDeque<>();
        // Seed: border cells that open towards the outside
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if ((i == 0 && (grid[i][j] & 1) != 0) || (i == m - 1 && (grid[i][j] & 4) != 0)
                        || (j == 0 && (grid[i][j] & 8) != 0) || (j == n - 1 && (grid[i][j] & 2) != 0)) {
                    q.add(new int[]{i, j, 1});
                    vis[i][j] = 1;
                }
            }
        }

        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};
        int[] bits = {1, 2, 4, 8};   // up, right, down, left
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1], step = cur[2];

            if (r == target[0] && c == target[1]) return step;   // First arrival is the shortest
            for (int i = 0; i < 4; i++) {
                if ((grid[r][c] & bits[i]) != 0) {   // Move only where the bit allows
                    int nRow = r + delRow[i];
                    int nCol = c + delCol[i];
                    if (nRow >= 0 && nRow < m && nCol >= 0 && nCol < n && vis[nRow][nCol] == 0) {
                        vis[nRow][nCol] = 1;
                        q.add(new int[]{nRow, nCol, step + 1});
                    }
                }
            }
        }
        return -1;
    }
}