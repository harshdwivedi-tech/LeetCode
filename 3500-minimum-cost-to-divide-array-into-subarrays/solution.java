// 33 ms | 46.2 MB
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;

            for (int j = 0; j < i; j++) {

                long subarrayCost = prefixCost[i] - prefixCost[j];

                long currentCost = prefixNums[i] * subarrayCost;

                long extraCost = k * (prefixCost[n] - prefixCost[j]);

                long totalCost = dp[j] + currentCost + extraCost;

                dp[i] = Math.min(dp[i], totalCost);
            }
        }

        return dp[n];
    }
}