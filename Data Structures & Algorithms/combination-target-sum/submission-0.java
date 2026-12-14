class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        dfs(nums, target, 0, 0, new ArrayList<>(), res);
        return res;
    }

    private void dfs(int[] nums, int target, int index, int sum, List<Integer> path, List<List<Integer>> res) {
        if (sum > target) return;

        if (sum == target) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = index; i < nums.length; i++) {
            path.add(nums[i]);
            dfs(nums, target, i, sum + nums[i], path, res);
            path.remove(Integer.valueOf(nums[i]));
        }
    }
}
