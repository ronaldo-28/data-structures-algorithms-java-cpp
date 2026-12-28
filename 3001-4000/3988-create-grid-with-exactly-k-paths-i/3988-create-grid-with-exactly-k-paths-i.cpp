class Solution {
public:
    vector<string> createGrid(int m, int n, int k) {
        int valid = 1;

        vector<string> res(m, string(n, '#'));

        // Create one valid path
        for(int j = 0; j < n; j++)
            res[0][j] = '.';

        for(int i = 0; i < m; i++)
            res[i][n-1] = '.';

        if(n == 1 || m == 1) {
            if(k > 1) return {};
            return res;
        }

        int col = n - 2;
        int row = 1;

        while(col >= 0 && valid < k) {
            res[row][col] = '.';
            valid++;

            row++;

            if(row >= m) {
                row = 1;
                col--;
            }
        }

        if(valid != k) return {};

        // Special case
        if(m == 3 && n >= 3 && k == 4) {
            res[0][n-1] = '#';
        }

        return res;
    }
};