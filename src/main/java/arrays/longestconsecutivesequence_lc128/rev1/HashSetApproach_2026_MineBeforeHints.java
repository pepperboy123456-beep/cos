/*
 * HashtableApproach.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.longestconsecutivesequence_lc128.rev1;

import java.util.HashSet;

/**
 * @author aftabhassan
 *
 */
public class HashSetApproach_2026_MineBeforeHints {
    public static void main( String[] args ) {
        HashSetApproach_2026_MineBeforeHints obj = new HashSetApproach_2026_MineBeforeHints();
        
        int[] a = {6, 100, 4, 200, 1, 3, 2, 5, 7};
        System.out.println( obj.longestConsecutive( a ) );
    }
    
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<Integer>();
        int maxCount = 1;

        for(int i=0;i<nums.length;i++) {
            set.add(nums[i]);
        }

        for(int i=0;i<nums.length;i++) {
            boolean isStart = !set.contains(nums[i]-1);
            if(isStart) {
                int count = 1;

                while(true) {
                    if(set.contains(nums[i] + count)) {
                        count++;
                    } else {
                        maxCount = Math.max(count, maxCount);
                        break;
                    }
                }
            }
        }

        return maxCount;
    }
}
