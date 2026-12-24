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
        if(nums == null || nums.length == 0) {
            return  0;
        }

        HashSet<Integer> set = new HashSet<>();
        int longest = 1;
        int length = 1;

        for(int i=0;i<nums.length;i++) {
            set.add(nums[i]);
        }

        for(int i=0;i<nums.length;i++) {
            if(!set.contains(nums[i]-1)) {
                length = 1;
                int next = nums[i] + 1;

                while(true) {
                    if(set.contains(next)) {
                        next++;
                        length++;
                    } else {
                        break;
                    }
                }

                longest = Math.max(length, longest);
            }
        }

        return longest;
    }
}
