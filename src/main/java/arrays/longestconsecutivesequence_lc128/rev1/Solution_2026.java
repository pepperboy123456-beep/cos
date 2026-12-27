package arrays.longestconsecutivesequence_lc128.rev1;

import java.util.HashSet;

/**
 * @author aftabhassan
 *
 */
public class Solution_2026 {
    public static void main( String[] args ) {
        Solution_2026 obj = new Solution_2026();
        
        int[] a = {6, 100, 4, 200, 1, 3, 2, 5, 7};
        System.out.println( obj.longestConsecutive( a ) );
    }
    
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        int longest = 0;

        if(nums == null) {
            return 0;
        }

        for(int i=0;i<nums.length;i++) {
            seen.add(nums[i]);
        }

        for(int num: seen) {
            if(num == Integer.MIN_VALUE || !seen.contains(num-1)) {
                int count = 1;

                while(true) {
                    if((long) num + count <= Integer.MAX_VALUE && seen.contains(num + count)) {
                        count++;
                    } else {
                        break;
                    }
                }
                longest = Math.max(longest, count);
            }
        }

        return  longest;
    }
}
