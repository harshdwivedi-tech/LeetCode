// 0 ms | 44.4 MB
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {

        if (root == null) {
            return false;
        }

        targetSum = targetSum - root.val;

        if (root.left == null && root.right == null) {
            return targetSum == 0;
        }

        boolean leftPath = hasPathSum(root.left, targetSum);
        boolean rightPath = hasPathSum(root.right, targetSum);

        return leftPath || rightPath;
    }
}