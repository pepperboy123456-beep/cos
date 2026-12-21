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
package dynamicprogramming.maximumsubarray_lc53.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
    }
    
    //-2,1,-3,4,-1,2,1,-5,4
    public int maxSubArray(int[] a) {
        
        int max = Integer.MIN_VALUE;
        
        int prev = 0;
        int current = 0;
        for(int i = 0;i<a.length;i++)
        {
            current = Math.max(prev+a[i], a[i]);
            max = Math.max(max, current);
            
            prev = current;
        }
        
        return max;
    }
    
    public int maxSubArrayExtraSpace(int[] a) {
        
        int max = Integer.MIN_VALUE;
        
        int[] temp = new int[a.length];
        for(int i = 0;i<a.length;i++)
        {
            if(i == 0)
                temp[i] = a[i];
            else
                temp[i] = Math.max(temp[i-1]+a[i], a[i]);
            
            max = Math.max(max, temp[i]);
        }
        
        return max;
    }
}
