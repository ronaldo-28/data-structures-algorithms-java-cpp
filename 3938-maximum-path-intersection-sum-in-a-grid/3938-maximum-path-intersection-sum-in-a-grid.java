class Solution {
    public int maxScore(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int best = Integer.MIN_VALUE;
        for (int r = 0; r < rows; r++) {
            int end = grid[r][0];
            for (int c = 1; c < cols; c++) {
                int extended = end + grid[r][c];
                best = Math.max(best, extended);
                end = Math.max(grid[r][c], extended);
                if (r > 0 && r + 1 < rows && c + 1 < cols) best = Math.max(best, grid[r][c]);
            }
        }
        for (int c = 0; c < cols; c++) {
            int end = grid[0][c];
            for (int r = 1; r < rows; r++) {
                int extended = end + grid[r][c];
                best = Math.max(best, extended);
                end = Math.max(grid[r][c], extended);
            }
        }
        return best;
    }
}