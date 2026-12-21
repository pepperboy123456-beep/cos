/*
 * WaterHolder.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.trappingrainwater_lc42.rev1;

/**
 * @author aftabhassan
 *
 *https://leetcode.com/problems/trapping-rain-water/
 *Find the sigma of water that can be held in all holes
 *
 *W = i=0 to a.length-1 sigmaW[i] = Math.min(maxLeft from i, maxRight from i) - a[i]
 */
public class TrappingRainWater_LC42 {
    public static void main( String[] args ) {
        TrappingRainWater_LC42 obj = new TrappingRainWater_LC42();
//        int[] a = {0,1,0,2,1,0,1,3,2,1,2,1};
        int[] a = {2, 5, 1, 3, 6, 3, 11, 9, 10, 6, 7, 8, 3, 2, 4};
        System.out.println( obj.trap( a ) );
    }
    
    public int trap( int[] a)
    {
        if( a == null )
            return 0;
        
        if( a.length == 0 )
            return 0;
        
        int[] maxLeft = populateMaxLeft( a );
        int[] maxRight = populateMaxRight( a );
        
        int sum = 0;
        for(int i = 0;i<a.length;i++)
        {
            sum += Math.min( maxLeft[i], maxRight[i] ) - a[i];
        }
        return sum;
    }
    
    public int[] populateMaxLeft(int[] a)
    {
        int maxSoFar = Integer.MIN_VALUE;
        int[] output = new int[a.length];
        for(int i = 0;i<a.length;i++)
        {
            maxSoFar = Math.max( maxSoFar, a[i] );
            output[i] = maxSoFar;
        }
        
        return output;
    }
    
    public int[] populateMaxRight(int[] a)
    {
        int maxSoFar = Integer.MIN_VALUE;
        int[] output = new int[a.length];
        for(int i =a.length-1;i>=0;i--)
        {
            maxSoFar = Math.max( maxSoFar, a[i] );
            output[i] = maxSoFar;
        }
        
        return output;
    }
}
