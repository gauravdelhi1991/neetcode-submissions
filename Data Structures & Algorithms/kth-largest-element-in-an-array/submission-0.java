class Solution {
    public int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int pivotIndex = quickSelect(nums, left, right);

            if (pivotIndex == target) {
                return nums[pivotIndex];
            } else if (pivotIndex < target) {
                left = pivotIndex + 1;
            } else {
                right = pivotIndex - 1;
            }
        }

        return nums[0];
    }

    private int quickSelect(int[] nums, int left, int right) {
        Random rand = new Random();

        int randInd = left + rand.nextInt(right - left + 1);
        swap(nums, randInd, right);

        int pivot = nums[right];
        int stored = left;

        for (int i = left; i<right; i++) {
            if (nums[i] < pivot) {
                swap(nums, stored, i);
                stored++;
            }
        }

        swap(nums, stored, right);
        return stored;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
