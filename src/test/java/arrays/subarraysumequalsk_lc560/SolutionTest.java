package arrays.subarraysumequalsk_lc560;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {
    @Test
    void countsOverlappingSubarrays() {
        assertEquals(2, new Solution().subarraySum(new int[]{1, 1, 1}, 2));
    }

    @Test
    void countsRepeatedPrefixSumsWithNegativeNumbers() {
        assertEquals(3, new Solution().subarraySum(new int[]{1, -1, 1}, 1));
    }

    @Test
    void countsZeroSumSubarraysWithoutCountingEmptySubarrays() {
        assertEquals(6, new Solution().subarraySum(new int[]{0, 0, 0}, 0));
    }
}
