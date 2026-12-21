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
package arrays.findallnumbersdisappearedinanarray_lc448.rev2;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> output = new ArrayList<Integer>();
        for(int i = 0;i<nums.length;i++)
        {
            int pos = Math.abs(nums[i])-1;
            if(nums[pos] > 0)
                nums[pos] *= -1;
        }
        
        for(int i = 0;i<nums.length;i++)
        {
            if(nums[i] > 0)
            {
                output.add(i+1);
            }
        }
        
        return output;
    }
}