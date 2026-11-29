// 49 ms | 46.2 MB
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
                int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(parent, requests[i][0]);
            int v = find(parent, requests[i][1]);

            if (u == v) {
                result[i] = true;
                continue;
            }

            boolean canAccept = true;

            for (int[] restriction : restrictions) {
                int x = find(parent, restriction[0]);
                int y = find(parent, restriction[1]);

                if ((x == u && y == v) || (x == v && y == u)) {
                    canAccept = false;
                    break;
                }
            }

            if (canAccept) {
                union(parent, rank, u, v);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int[] rank, int x, int y) {
        if (rank[x] < rank[y]) {
            parent[x] = y;
        } else if (rank[x] > rank[y]) {
            parent[y] = x;
        } else {
            parent[y] = x;
            rank[x]++;
        }
    }
}