/*
 * Recursive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.houserobber_lc198;

/**
 * @author aftabhassan
 *
 */
public class IterativeOptimized {
    public static void main(String[] args) {
//        int[] nums = {2, 1, 1, 2};
//        int[] nums = {2, -1000, 5};
        int[] nums = {3, 10, 4, 20, 5};
        
        IterativeOptimized obj = new IterativeOptimized();
        
        System.out.println(obj.rob(nums));
    }
    
    public int rob(int[] nums) {
        
        if(nums == null || nums.length == 0)
            return 0;
        
        int with  = 0, without = 0;
        for(int i = 0;i<nums.length;i++)
        {
            int prevWith = with;
            with = without + nums[i];
            without = Math.max(prevWith, without);
        }
        
        return Math.max(with, without);
    }
}
