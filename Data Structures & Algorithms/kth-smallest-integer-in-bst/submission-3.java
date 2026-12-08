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
    public int kthSmallest(TreeNode root, int k) {
        int[] temp = new int[]{k, Integer.MIN_VALUE};
        dfs(root, temp);
        return temp[1];
    }

    private void dfs(TreeNode root, int[] result) {
        if (root == null || result[0] == 0) return;

        dfs(root.left, result);
        result[0] -= 1;
        if (result[0] == 0) {
            result[1] = root.val;
            return;
        }
        dfs(root.right, result);
    }
}
