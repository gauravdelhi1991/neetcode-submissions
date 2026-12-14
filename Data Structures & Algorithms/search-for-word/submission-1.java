class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        boolean found = false;

        for (int row = 0; row < rows && !found; row++) {
            for (int col = 0; col < cols && !found; col++) {
                if (board[row][col] == word.charAt(0)) {
                    System.out.println(String.format("First %c", board[row][col]));
                    found = dfs(board, word, row, col, 0, new boolean[rows][cols], rows, cols);
                }
            }
        }

        return found;
    }

    private boolean dfs(char[][] board, String word, int row, int col, int index, boolean[][] visited, int rows, int cols) {
        if (row < 0 || row >= rows || col < 0 || col >= cols || visited[row][col] || board[row][col] != word.charAt(index)) return false;

        //System.out.println(String.format("%d %d %c", row, col, board[row][col]));

        if ((index + 1) == word.length()) return true;

        visited[row][col] = true;

        int[][] dirs = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        boolean found = false;

        for (int[] dir : dirs) {
            int nr = row + dir[0];
            int nc = col + dir[1];

            found = dfs(board, word, nr, nc, index + 1, visited, rows, cols);

            if (found) break;
        }

        visited[row][col] = false;

        return found;
    }
}
