class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }

        return dfs(text1, text2, 0, 0, dp,m ,n);
    }

    private int dfs(String text1, String text2, int i, int j, int[][] dp, int m, int n) {
        if (i == m || j == n) return 0;
        if (dp[i][j] != -1) return dp[i][j];

        if (text1.charAt(i) == text2.charAt(j)) {
            dp[i][j] = 1 + dfs(text1, text2, i+1, j+1, dp,m ,n);
        } else {
            dp[i][j] = Math.max(dfs(text1, text2, i+1, j, dp,m ,n), dfs(text1, text2, i, j+1, dp,m ,n));
        }

        return dp[i][j];
    }
}
