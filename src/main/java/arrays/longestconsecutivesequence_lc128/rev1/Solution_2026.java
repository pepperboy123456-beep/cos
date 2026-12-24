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

        for(int num : set) {
            if(num == Integer.MIN_VALUE || !set.contains(num-1)) {
                length = 1;
                int next = num;

                while(next != Integer.MAX_VALUE && set.contains(next+1)) {
                    next++;
                    length++;
                }

                longest = Math.max(length, longest);
            }
        }

        return longest;
    }
}
