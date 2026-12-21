package arrays.subarraysumequalsk_lc560;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1};
        int k = 2;

        System.out.println(new Solution().subarraySum(nums, k));
    }

    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixSumFrequency = new HashMap<>();

        // Empty prefix has sum 0.
        prefixSumFrequency.put(0, 1);

        int runningSum = 0;
        int count = 0;

        for (int number : nums) {
            runningSum += number;

            // Find earlier prefix sums that give a subarray sum of k.
            int targetPrefixSum = runningSum - k;

            count += prefixSumFrequency.getOrDefault(targetPrefixSum, 0);

            // Record the current prefix sum.
            prefixSumFrequency.put(
                runningSum,
                prefixSumFrequency.getOrDefault(runningSum, 0) + 1
            );
        }

        return count;
    }
}
