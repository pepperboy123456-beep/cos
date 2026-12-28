package dynamicprogramming.maximumproductsubarray_lc152.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution_2026 {
    public static void main(String[] args) {
        Solution_2026 obj = new Solution_2026();

        int[] a = {-2};
        System.out.println(obj.maxProduct(a));
    }

    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int result = nums[0];
        int[] maxHere = new int[nums.length];
        int[] minHere = new int[nums.length];
        maxHere[0] = nums[0];
        minHere[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int a = nums[i];
            int b = maxHere[i - 1] * nums[i];
            int c = minHere[i - 1] * nums[i];

            maxHere[i] = Math.max(a, Math.max(b, c));
            minHere[i] = Math.min(a, Math.min(b, c));

            result = Math.max(result, maxHere[i]);
        }

        return result;
    }
}
