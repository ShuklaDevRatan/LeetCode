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

    public boolean isBalanced(TreeNode root) {

        return checkHeight(root) != -1;
    }

    public int checkHeight(TreeNode root) {

        // Base Case
        if (root == null) {
            return 0;
        }

        // Check Left Subtree
        int left = checkHeight(root.left);

        if (left == -1) {
            return -1;
        }

        // Check Right Subtree
        int right = checkHeight(root.right);

        if (right == -1) {
            return -1;
        }

        // Check Height Difference
        if (Math.abs(left - right) > 1) {
            return -1;
        }

        // Return Height
        return 1 + Math.max(left, right);
    }
}