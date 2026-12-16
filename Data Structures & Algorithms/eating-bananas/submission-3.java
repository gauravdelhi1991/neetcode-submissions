class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = piles[0];

        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        int res = Integer.MAX_VALUE;

        while (left <= right) {
            int mid = (left + right) /2;

            int hour = hours(piles, mid);

            if (hour <= h) {
                res = Math.min(res, mid);
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return res;
    }

    private int hours(int[] piles, int rate) {
        int count = 0;

        for (int pile : piles) {
            count += Math.ceil((double) pile/rate);
        }

        return count;
    }
}
