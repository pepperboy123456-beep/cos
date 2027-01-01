package binarysearch.findpeakelement_lc162.rev2;

/**
 * LC162 - Find Peak Element
 *
 * Reviewed together on December 31, 2026.
 * Optimized algorithm and implementation were supplied during a guided walkthrough.
 * Reimplement independently on a future spaced revision.
 */
public class Solution_2026 {
    public static void main(String[] args) {
        Solution_2026 obj = new Solution_2026();
        int[] a = {2, 5, 9, 6, 3, 7, 4};
        System.out.println(obj.findPeakElement(a));
    }

    public int findPeakElement(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] < nums[mid + 1]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
