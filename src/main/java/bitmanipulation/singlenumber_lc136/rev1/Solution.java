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
package bitmanipulation.singlenumber_lc136.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
    }
    
    public int singleNumber(int[] nums) {
        int num = 0;
        
        for(int i = 0;i<nums.length;i++)
        {
            num ^= nums[i];
        }
        
        return num;
    }
}
