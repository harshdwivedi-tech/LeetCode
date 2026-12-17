// 22 ms | 166.1 MB
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int maxLength = 3;

        maxLength = Math.max(maxLength, right[1] + 1);
        maxLength = Math.max(maxLength, left[n - 2] + 1);

        for (int i = 1; i < n - 1; i++) {

            maxLength = Math.max(maxLength, left[i - 1] + 1);
            maxLength = Math.max(maxLength, right[i + 1] + 1);

            int gap = nums[i + 1] - nums[i - 1];

            if (gap % 2 != 0) {
                continue;
            }

            int diff = gap / 2;
            int leftCount = 1;
            int rightCount = 1;

            if (i >= 2 && nums[i - 1] - nums[i - 2] == diff) {
                leftCount = left[i - 1];
            }

            if (i + 2 < n && nums[i + 2] - nums[i + 1] == diff) {
                rightCount = right[i + 1];
            }

            int currentLength = leftCount + rightCount + 1;

            maxLength = Math.max(maxLength, currentLength);
        }

        return maxLength;
    }
}