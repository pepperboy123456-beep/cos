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
public class Practice2 {
    public static void main( String[] args ) {
        Practice2 obj = new Practice2();
//        int[] a = {0,1,0,2,1,0,1,3,2,1,2,1};
        int[] a = {4, 2, 3};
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
        for(int i = 1;i<a.length-1;i++)
        {
            sum += Math.max(0, Math.min(maxLeft[i], maxRight[i]) - a[i]);
        }
        return sum;
    }
    
    public int[] populateMaxLeft(int[] a)
    {
        int[] output = new int[a.length];
        int max = a[0];
        for(int i = 1;i<a.length;i++)
        {
            max = Math.max(max, a[i-1]);
            output[i] = max;
        }
        return output;
    }
    
    public int[] populateMaxRight(int[] a)
    {
        int[] output = new int[a.length];
        output[a.length-1] = 0;
        int max = 0;
        for(int i = a.length-2;i>=0;i--)
        {
            max = Math.max(max, a[i+1]);
            output[i] = max;
        }
        return output;
    }
}
