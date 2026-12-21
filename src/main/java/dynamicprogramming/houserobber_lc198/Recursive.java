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
public class Recursive {
    public static void main(String[] args) {
        
    }
    
    public int rob(int[] nums) {
        
        if(nums == null || nums.length == 0)
            return 0;
        
        return rob(nums, 0);
    }
    
    public int rob(int[] nums, int i) {
        
        if(i >= nums.length)
            return 0;
        
        int yesRob = rob(nums, i+2) + nums[i];
        int noRob = rob(nums, i+1) + 0;
        return Math.max(yesRob, noRob);
    }
}
