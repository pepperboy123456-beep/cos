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
public class Practice {
    public static void main(String[] args) {
        
    }
    
    public int maxSubArray(int[] a) {
        
        int max = Integer.MIN_VALUE;
        
        int current = 0;
        for(int i = 0;i<a.length;i++)
        {
            current = Math.max(current+a[i], a[i]);
            max = Math.max(max, current);
        }
        
        return max;
    }
}
