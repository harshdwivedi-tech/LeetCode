// 3 ms | 45.4 MB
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

    int index = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        index = 0;
        return constructTree(preorder, inorder, 0, inorder.length - 1);
    }

    private TreeNode constructTree(int[] preorder, int[] inorder,
                                   int start, int end) {

        if (start > end) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[index]);
        index++;

        int position = start;

        while (inorder[position] != root.val) {
            position++;
        }

        root.left = constructTree(preorder, inorder, start, position - 1);

        root.right = constructTree(preorder, inorder, position + 1, end);

        return root; 
    }
}