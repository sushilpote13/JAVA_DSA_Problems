
class Solution {
    public int singleNonDuplicate(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (mid % 2 == 0) {

                if (nums[mid] == nums[mid + 1]) {
                    // Pair is correct, single is on right
                    low = mid + 2;
                } else {
                    // Pair is broken, single is on left
                    high = mid;
                }

            } else {

                if (nums[mid] == nums[mid - 1]) {
                    // Pair is correct, single is on right
                    low = mid + 1;
                } else {
                    // Pair is broken, single is on left
                    high = mid - 1;
                }
            }
        }

        return nums[low];
    }
}
