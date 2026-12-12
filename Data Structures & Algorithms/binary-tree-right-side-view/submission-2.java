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
    public List<Integer> rightSideView(TreeNode root) {
        Map<Integer, Integer> map = new HashMap<>();

        dfs(root, 0, map);

        return map.values().stream().toList();
    }

    private void dfs(TreeNode root, int depth, Map<Integer, Integer> map) {
        if (root == null) return;

        map.put(depth, root.val);

        dfs(root.left, depth + 1, map);

        dfs(root.right, depth + 1, map);
    }
}
