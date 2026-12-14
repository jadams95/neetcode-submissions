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
public class Codec {

    private static final String NULL = "N";
    private static final char SEP = '#';

    // Encodes a tree to a single string (preorder with null markers).
    public String serialize(TreeNode root) {
        StringBuilder build = new StringBuilder();
        dfsTree(root, build);
        return build.toString();
    }

    private void dfsTree(TreeNode node, StringBuilder build) {
        if (node == null) {
            build.append(NULL).append(SEP);   // record the missing child
            return;
        }
        build.append(node.val).append(SEP);
        dfsTree(node.left, build);
        dfsTree(node.right, build);
    }

    private int idx;

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] parts = data.split(String.valueOf(SEP));
        idx = 0;
        return build(parts);
    }

    private TreeNode build(String[] parts) {
        String token = parts[idx++];
        if (token.equals(NULL)) {
            return null;                      // this child slot is empty
        }
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = build(parts);             // next tokens describe the left subtree
        node.right = build(parts);            // then the right subtree
        return node;
    }
}