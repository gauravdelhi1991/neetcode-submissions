class Solution {
    public int uniquePaths(int m, int n) {

        int[][] matrix = new int[m][n];
        matrix[m - 1][n - 1] = 1;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (i == m - 1 && j == n - 1) continue;
                matrix[i][j] = (i < (m - 1) ? matrix[i + 1][j] : 0) + (j < (n - 1) ? matrix[i][j+1] : 0);
            }
        }

        return matrix[0][0];
    }

    private void dfs(int m, int n, int[] ans) {

    }
}
