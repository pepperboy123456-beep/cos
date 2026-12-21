/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.targetsum_lc494;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        int[] nums = new int[5];
        Arrays.fill(nums, 1);
        System.out.println(obj.findTargetSumWays(nums, 3));
    }
    
    public int findTargetSumWays(int[] nums, int S) {
        
        return findTargetSumWays(nums, 0, 0, S);
    }
    public int findTargetSumWays(int[] nums, int i, int currentSum, int target) {
        
        if(i == nums.length)
        {
            if(currentSum == target)
                return 1;
            return 0;
        }
        
        int plus = findTargetSumWays(nums, i+1, currentSum+nums[i], target);
        int minus = findTargetSumWays(nums, i+1, currentSum-nums[i], target);
        
        return plus + minus;
    }
}
