/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.maxconsecutiveones_lc485.rev2;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public int findMaxConsecutiveOnes(int[] nums) {
        
        int currentCount = 0;
        int max = 0;
        for(int i= 0;i<nums.length;i++)
        {
            if(nums[i] == 1)
            {
                currentCount++;
            }
            else
            {
                currentCount = 0;
            }
            
            max = Math.max(max, currentCount);
        }
        
        return max;
    }
}