class Solution {
    public String[] createGrid(int m, int n, int k) {
        int rows = 1;
        int cols = 1;
        if (k > 1) {
            if (m >= 2 && n >= k) {
                rows = 2;
                cols = k;
            } else if (m >= k && n >= 2) {
                rows = k;
                cols = 2;
            } else if (k == 4 && m >= 3 && n >= 3) {
                rows = 3;
                cols = 3;
            } else {
                return new String[0];
            }
        }

        char[][] grid = new char[m][n];
        for (int r = 0; r < m; r++) {
            java.util.Arrays.fill(grid[r], '#');
        }

        for (int r = 0; r < rows; r++) {
            java.util.Arrays.fill(grid[r], 0, cols, '.');
        }
        if (rows == 3 && cols == 3) {
            grid[0][2] = '#';
            grid[2][0] = '#';
        }

        // Extend the block's exit with a single path to the destination.
        for (int r = rows; r < m; r++) {
            grid[r][cols - 1] = '.';
        }
        for (int c = cols; c < n; c++) {
            grid[m - 1][c] = '.';
        }

        String[] answer = new String[m];
        for (int r = 0; r < m; r++) {
            answer[r] = new String(grid[r]);
        }
        return answer;
    }
}