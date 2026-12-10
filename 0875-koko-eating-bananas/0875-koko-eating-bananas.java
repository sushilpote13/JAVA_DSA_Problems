
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int maxPiles = 0;

        for (int i : piles) {
            maxPiles = Math.max(i, maxPiles);
        }

        int low = 1;
        int high = maxPiles;
        int ans = maxPiles;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            long hrs = 0;

            for (int i : piles) {
                hrs += ((long) i + mid - 1) / mid;
            }

            if (hrs <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
