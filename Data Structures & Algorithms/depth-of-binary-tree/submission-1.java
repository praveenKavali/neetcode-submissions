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
    public int maxDepth(TreeNode root) {
        return max(root, 0);
    }

    public int max(TreeNode root, int ans) {
        if (root == null) return ans;
        int left = max(root.left, ans+1);
        if (root == null) return ans;
        int right = max(root.right, ans+1);
        return Math.max(left, right);
    }
}
