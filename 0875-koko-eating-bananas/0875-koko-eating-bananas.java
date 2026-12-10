
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = 0;

        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        while (low < high) {

            int mid = low + (high - low) / 2;
            long hrs = 0;

            for (int pile : piles) {
                hrs += pile / mid;

                if (pile % mid != 0) {
                    hrs++;
                }

                // No need to calculate further
                if (hrs > h) {
                    break;
                }
            }

            if (hrs <= h) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}
