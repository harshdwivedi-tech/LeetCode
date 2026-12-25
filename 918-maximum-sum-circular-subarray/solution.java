// 10 ms | 51.1 MB
class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;

        int[] maxDP = new int[n];
        int[] minDP = new int[n];

        maxDP[0] = nums[0];
        minDP[0] = nums[0];

        int maxSum = nums[0];
        int minSum = nums[0];
        int totalSum = nums[0];

        for (int i = 1; i < n; i++) {
            maxDP[i] = Math.max(nums[i], maxDP[i - 1] + nums[i]);
            minDP[i] = Math.min(nums[i], minDP[i - 1] + nums[i]);

            maxSum = Math.max(maxSum, maxDP[i]);
            minSum = Math.min(minSum, minDP[i]);

            totalSum += nums[i];
        }

        if (maxSum < 0) {
            return maxSum;
        }

        int circularSum = totalSum - minSum;

        return Math.max(maxSum, circularSum);
    }
}