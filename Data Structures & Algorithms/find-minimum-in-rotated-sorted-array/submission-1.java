class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int min = Integer.MAX_VALUE;

        while (left <= right) {
            if (nums[left] <= nums[right]) {
                min = nums[left];
                break;
            }
            int mid = (left + right) / 2;

            if (nums[left] <= nums[mid]) {
                min = Math.min(min, nums[mid]);
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return min;
    }
}
