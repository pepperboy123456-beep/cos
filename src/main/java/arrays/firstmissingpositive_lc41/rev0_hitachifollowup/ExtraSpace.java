/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. all rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.firstmissingpositive_lc41.rev0_hitachifollowup;

import java.util.HashSet;

/**
 * @author aftabhassan
 *
 */
public class ExtraSpace {
    public static void main(String[] args) {
        ExtraSpace obj = new ExtraSpace();
        
        int[] a = {1};
        System.out.println(obj.firstMissingPositive(a));
    }
    
public int firstMissingPositive(int[] nums) {        
        HashSet<Integer> set = new HashSet<>();        
        for(int i = 0;i<nums.length;i++)
            set.add(nums[i]);
        
        int i = 1;
        for(i = 1;i<=nums.length;i++)
        {
            if(!set.contains(i))
                return i;
        }
        return i;
    }
}
