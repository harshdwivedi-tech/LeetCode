// 4 ms | 90.7 MB
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        boolean[][] visited = new boolean[m][n];
        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !visited[i][j]) {
                    int lastRow = i;
                    int lastCol = j;
                    while (lastRow + 1 < m &&
                           land[lastRow + 1][j] == 1) {
                        lastRow++;
                    }

                    while (lastCol + 1 < n &&
                           land[i][lastCol + 1] == 1) {
                        lastCol++;
                    }
                    for (int r = i; r <= lastRow; r++) {
                        for (int c = j; c <= lastCol; c++) {
                            visited[r][c] = true;
                        }
                    }

                    result.add(new int[]{i, j, lastRow, lastCol});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}