class Solution {
    public void solve(char[][] board) {
        Queue<int[]> boundaryZeroes = new LinkedList<>();
        int rows = board.length;
        int cols = board[0].length;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if ((row == 0 || row == (rows - 1) || col == 0 || col == (cols - 1)) && board[row][col] == 'O') {
                    boundaryZeroes.offer(new int[]{row, col});
                }
            }
        }

        int[][] dirs = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        while (!boundaryZeroes.isEmpty()) {
            int size = boundaryZeroes.size();

            for (int i = 0; i < size; i++) {
                int[] node = boundaryZeroes.poll();
                int row = node[0];
                int col = node[1];

                board[row][col] = 'S';

                for (int[] dir : dirs) {
                    int nr = row+dir[0];
                    int nc = col+dir[1];
                    if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || board[nr][nc] != 'O') continue;
                    boundaryZeroes.offer(new int[]{nr, nc});
                }
            }

        }
        
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (board[row][col] == 'O') {
                    board[row][col] = 'X';
                } else if (board[row][col] == 'S') {
                    board[row][col] = 'O';
                }
            }
        }
    }
}
