// 5 ms | 45.9 MB
class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;

        int[] cells = new int[n * n + 1];

        int index = 1;
        boolean leftToRight = true;
        for (int i = n - 1; i >= 0; i--) {
            if (leftToRight) {
                for (int j = 0; j < n; j++) {
                    cells[index++] = board[i][j];
                }
            } else {
                for (int j = n - 1; j >= 0; j--) {
                    cells[index++] = board[i][j];
                }
            }

            leftToRight = !leftToRight;
        }

        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[n * n + 1];

        queue.offer(1);
        visited[1] = true;

        int moves = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int current = queue.poll();

                if (current == n * n) {
                    return moves;
                }

                for (int dice = 1; dice <= 6; dice++) {
                    int next = current + dice;

                    if (next > n * n) {
                        break;
                    }

                    // Check for a snake or ladder
                    if (cells[next] != -1) {
                        next = cells[next];
                    }

                    if (!visited[next]) {
                        queue.offer(next);
                        visited[next] = true;
                    }
                }
            }

            moves++;
        }

        return -1;
    }
}