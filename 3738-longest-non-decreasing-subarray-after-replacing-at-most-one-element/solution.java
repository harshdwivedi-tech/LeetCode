// 17 ms | 116.9 MB
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        int maxLength = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }

            maxLength = Math.max(maxLength, left[i]);
        }

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }
        for (int i = 0; i < n; i++) {
            int leftLength = 0;
            int rightLength = 0;

            if (i > 0) {
                leftLength = left[i - 1];
            }

            if (i < n - 1) {
                rightLength = right[i + 1];
            }

            maxLength = Math.max(maxLength, leftLength + 1);
            maxLength = Math.max(maxLength, rightLength + 1);
            if (i > 0 && i < n - 1) {
                if (nums[i - 1] <= nums[i + 1]) {
                    int length = leftLength + 1 + rightLength;
                    maxLength = Math.max(maxLength, length);
                }
            }
        }

        return maxLength;
    }
}