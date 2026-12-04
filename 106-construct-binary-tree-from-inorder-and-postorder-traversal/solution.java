// 3 ms | 45.1 MB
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
    int postIndex;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        postIndex = postorder.length - 1;

        return constructTree(inorder, postorder, 0, inorder.length - 1);
    }

    private TreeNode constructTree(int[] inorder, int[] postorder,
                                   int start, int end) {

        if (start > end) {
            return null;
        }

        int rootValue = postorder[postIndex];
        postIndex--;

        TreeNode root = new TreeNode(rootValue);

        int index = start;

        for (int i = start; i <= end; i++) {
            if (inorder[i] == rootValue) {
                index = i;
                break;
            }
        }

        root.right = constructTree(inorder, postorder, index + 1, end);
        root.left = constructTree(inorder, postorder, start, index - 1);

        return root;
    }
}