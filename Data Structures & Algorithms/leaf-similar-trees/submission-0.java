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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        Stack<Integer> leaf1 = new Stack<Integer>();
        // que.add(root1);
        dfs(root1, leaf1);
        return dfs1(root2, leaf1) && leaf1.isEmpty();
    }

    private void dfs(TreeNode root, Stack<Integer> leaf){
        if (root == null){
            return;
        }
        if(root.left == null && root.right == null){
            leaf.push(root.val);
            return;
        }
        dfs(root.left, leaf);
        dfs(root.right, leaf);
    }

    private boolean dfs1(TreeNode root, Stack<Integer> leaf){
        if(root == null) return true;
        if(root.left == null && root.right == null){
            if(leaf.isEmpty()) return false;
            return leaf.pop() == root.val;
        }
        return dfs1(root.right, leaf) && dfs1(root.left, leaf);
    }
}
