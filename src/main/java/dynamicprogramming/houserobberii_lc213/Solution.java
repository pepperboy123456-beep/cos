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
package dynamicprogramming.houserobberii_lc213;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
//        int[] nums = {2, 1, 1, 2};
//        int[] nums = {2, -1000, 5};
        int[] nums = {3, 10, 4, 20, 5};
        
        Solution obj = new Solution();
        
        System.out.println(obj.rob(nums));
    }
    
    public int rob(int[] nums) {
        
        if(nums == null || nums.length == 0)
            return 0;
        
        if(nums.length == 1)
            return nums[0];
        
        return Math.max(rob(nums, 0, nums.length-2), rob(nums, 1, nums.length-1));
    }
    
    public int rob(int[] nums, int s, int e) {
        
        int with  = 0, without = 0;
        for(int i = s;i<=e;i++)
        {
            int prevWith = with;
            with = without + nums[i];
            without = Math.max(prevWith, without);
        }
        
        return Math.max(with, without);
    }
}
