/*
 * RecursiveNonPolynomial.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.burstballoons_lc312;

import java.util.ArrayList;

/**
 * @author aftabhassan
 *
 */
public class RecursiveNonPolynomial_TLE {
    public static void main(String[] args) {
//        int[] nums = {3, 1, 5, 8};
        int[] nums = {3, 1};
        
        RecursiveNonPolynomial_TLE obj = new RecursiveNonPolynomial_TLE();
        
        System.out.println(obj.maxCoins(nums));
    }
    
    public int maxCoins(int[] nums) {
        
        ArrayList<Integer> numsAl = new ArrayList<>();
        for(int i = 0;i<nums.length;i++)
            numsAl.add(nums[i]);
        return maxCoins(numsAl);
    }
    
    public int maxCoins(ArrayList<Integer> nums) {
        
        if(nums.size() == 0)
            return 0;
        
        int max = Integer.MIN_VALUE;
        for(int i = 0;i<nums.size();i++)
        {
            int valueRemoved = nums.get(i);
            int valueBeforeRemoved = (i-1)<0?1:nums.get(i-1);
            int valueAfterRemoved = (i+1)==nums.size()?1:nums.get(i+1);
            
            nums.remove(i);
            int rec = maxCoins(nums);
            max = Math.max(max, (valueBeforeRemoved*valueRemoved*valueAfterRemoved)+rec);
            
            nums.add(i, valueRemoved);
        }
        
        return max;
    }
}
