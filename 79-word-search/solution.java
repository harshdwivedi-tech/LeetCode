// 191 ms | 42.8 MB
class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (search(board, word, visited, i, j, 0)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private boolean search(char[][] board, String word,
                           boolean[][] visited, int row,
                           int col, int index) {

        if (index == word.length()) {
            return true;
        }

        if (row < 0 || row >= board.length ||
            col < 0 || col >= board[0].length) {
            return false;
        }

        if (visited[row][col] ||
            board[row][col] != word.charAt(index)) {
            return false;
        }

        visited[row][col] = true;

        boolean found =
            search(board, word, visited, row + 1, col, index + 1) ||
            search(board, word, visited, row - 1, col, index + 1) ||
            search(board, word, visited, row, col + 1, index + 1) ||
            search(board, word, visited, row, col - 1, index + 1);

        visited[row][col] = false;

        return found;
    }
}