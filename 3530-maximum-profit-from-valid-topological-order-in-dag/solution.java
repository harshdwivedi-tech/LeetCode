// 893 ms | 153.5 MB
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] parent = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            parent[v] |= (1 << u);
        }

        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);

        return solve(0, n, parent, score, dp);
    }

    private int solve(int mask, int n, int[] parent,
                      int[] score, int[] dp) {

        if (mask == (1 << n) - 1) {
            return 0;
        }

        if (dp[mask] != -1) {
            return dp[mask];
        }

        int position = Integer.bitCount(mask) + 1;
        int maxProfit = 0;

        for (int i = 0; i < n; i++) {

            if ((mask & (1 << i)) != 0) {
                continue;
            }

            if ((mask & parent[i]) == parent[i]) {

                int profit = score[i] * position;

                int nextMask = mask | (1 << i);

                profit += solve(nextMask, n, parent, score, dp);

                maxProfit = Math.max(maxProfit, profit);
            }
        }

        dp[mask] = maxProfit;

        return maxProfit;
    }
}