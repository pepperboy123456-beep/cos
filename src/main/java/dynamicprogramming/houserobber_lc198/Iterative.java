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
public class Iterative {
    public static void main(String[] args) {
//        int[] nums = {2, 1, 1, 2};
        int[] nums = {2, -1000, 5};
        
        Iterative obj = new Iterative();
        
        System.out.println(obj.rob(nums));
    }
    
    public int rob(int[] nums) {
        
        if(nums == null || nums.length == 0)
            return 0;
        
        int[] dpWith = new int[nums.length];
        int[] dpWithout = new int[nums.length];
        
        dpWith[0] = nums[0];
        dpWithout[0] = 0;
        for(int i = 1;i<nums.length;i++)
        {
            dpWith[i] = dpWithout[i-1] + nums[i];
            dpWithout[i] = Math.max(dpWith[i-1], dpWithout[i-1]);
        }
        
        return Math.max(dpWith[nums.length-1], dpWithout[nums.length-1]);
    }
}
