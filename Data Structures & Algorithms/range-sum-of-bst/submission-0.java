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
    public int rangeSumBST(TreeNode root, int low, int high) {
        return dfs(root, low, high);
    }

    private int dfs(TreeNode node, int low, int high) {
        if (node == null) {
            return 0;
        }

        // Too small: this node and its whole left subtree are out of range
        if (node.val < low) {
            return dfs(node.right, low, high);
        }

        // Too big: this node and its whole right subtree are out of range
        if (node.val > high) {
            return dfs(node.left, low, high);
        }

        // In range: count this node and check both sides
        return node.val
             + dfs(node.left, low, high)
             + dfs(node.right, low, high);
    }
}