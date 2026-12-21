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
public class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCount = 0;
        int count = 0;
        for(int i = 0;i<nums.length;i++)
        {
            if(nums[i] == 1)
                count +=1;
            else
            {
                maxCount = Math.max(maxCount, count);
                count = 0;
            }
        }
        
        maxCount = Math.max(maxCount, count);
        return maxCount;
    }
}