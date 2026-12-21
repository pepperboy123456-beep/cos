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
package dynamicprogramming.maximumproductsubarray_lc152.rev1;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        int[] a = {-2};
        System.out.println(obj.maxProduct(a));
    }
    
    public int maxProduct(int[] nums) {
        
        if(nums == null || nums.length == 0)
            return 0;
        
        int smallestEndingBeforeThisElement = nums[0];
        int largestEndingBeforeThisElement = nums[0];
        int smallestEndingHere = 0;
        int largestEndingHere = 0;
        int max = nums[0];
        for(int i = 1;i<nums.length;i++)
        {
            smallestEndingHere = Math.min(nums[i], Math.min(smallestEndingBeforeThisElement*nums[i], largestEndingBeforeThisElement*nums[i]));
            largestEndingHere = Math.max(nums[i], Math.max(smallestEndingBeforeThisElement*nums[i], largestEndingBeforeThisElement*nums[i]));
            
            smallestEndingBeforeThisElement = smallestEndingHere;
            largestEndingBeforeThisElement = largestEndingHere;
            max = Math.max(max, largestEndingHere);
        }
        
        return max;
    }
}
