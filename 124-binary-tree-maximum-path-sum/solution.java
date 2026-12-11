// 1 ms | 45.9 MB
class Solution {
    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        findPath(root);
        return maxSum;
    }

    private int findPath(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = findPath(root.left);
        int right = findPath(root.right);

        left = Math.max(0, left);
        right = Math.max(0, right);

        int currentSum = root.val + left + right;

        maxSum = Math.max(maxSum, currentSum);

        return root.val + Math.max(left, right);
    }
}