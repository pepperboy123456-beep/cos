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

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Sorting {
    public static void main(String[] args) {
        int[] a = {4, 4, 8, 8, 12};
        
        Sorting obj = new Sorting();
        
        System.out.println(obj.singleNumber(a));
    }
    
    public int singleNumber(int[] nums) {
        
        if(nums == null || nums.length == 0)
            return Integer.MAX_VALUE;
        
        Arrays.sort(nums);
        int i = 0;        
        while(i < nums.length)
        {
            if(i+1 < nums.length && nums[i] == nums[i+1])
                i += 2;
            else
                return nums[i];
        }
        
        return Integer.MAX_VALUE;
    }
}
