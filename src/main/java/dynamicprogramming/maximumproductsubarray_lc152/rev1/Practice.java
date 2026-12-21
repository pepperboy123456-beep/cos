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
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        int[] a = {2,3,-2,4};
        System.out.println(obj.maxProduct(a));
    }
    
    public int maxProduct(int[] nums) {
        
        if(nums == null || nums.length == 0)
            return 0;
        
        int smallest = nums[0];
        int largest = nums[0];
        int max = largest;
        
        for(int i = 1;i<nums.length;i++)
        {
            int smallestBefore = smallest;
            int largestBefore = largest;
            
            smallest = Math.min(nums[i], Math.min(smallestBefore*nums[i], largestBefore*nums[i]));
            largest = Math.max(nums[i], Math.max(smallestBefore*nums[i], largestBefore*nums[i]));
            
            max = Math.max(max, largest);
        }
        
        return max;
    }
}
