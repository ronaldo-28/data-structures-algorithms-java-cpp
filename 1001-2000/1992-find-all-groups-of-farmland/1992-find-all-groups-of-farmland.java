
class Solution {
    public static int[] dfs(int[][] land, int row, int col) {

        int mr = row;
        int mc = col;

        for (int i = row; i < land.length; i++) {
            if (land[i][col] != 1) {
                break;
            }
            mr = i;
        }

        for (int j = col; j < land[0].length; j++) {
            if (land[row][j] != 1) {
                break;
            }
            mc = j;
        }

        for (int i = row; i <= mr; i++) {
            for (int j = col; j <= mc; j++) {
                land[i][j] = 0;
            }
        }

        return new int[]{row, col, mr, mc};
    }

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int[] temp = dfs(land, i, j);
                    ans.add(temp);
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}