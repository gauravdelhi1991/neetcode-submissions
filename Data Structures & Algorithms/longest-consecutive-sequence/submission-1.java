class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> mem = new HashSet<>();
        for (int num : nums) {
            mem.add(num);
        }

        int max = 0;

        for (int num : nums) {
            if (!mem.contains(num - 1)) {
                int temp = num;
                int cur = 0;
                while (mem.contains(temp)) {
                    cur++;
                    temp++;
                }

                max = Math.max(cur, max);
            }
        }
        return max;
    }
}
